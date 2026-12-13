package frc.robot.telemetry;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

import edu.wpi.first.util.datalog.BooleanLogEntry;
import edu.wpi.first.util.datalog.DataLog;
import edu.wpi.first.util.datalog.DoubleLogEntry;
import edu.wpi.first.util.datalog.IntegerLogEntry;
import edu.wpi.first.util.datalog.StringLogEntry;

import edu.wpi.first.wpilibj.DataLogManager;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Timer;

public class TelemetryManager {
    
    private final TelemetryConfig config;

    // WPILib logging backend
    private final DataLog log;

    

    // Reusable logging entries
    private final List<TelemetrySubsystem> subsystems =
        new ArrayList<>();

    private final Map<String, DoubleLogEntry> doubleEntries = 
        new HashMap<>();

    private final Map<String, BooleanLogEntry> booleanEntries =
        new HashMap<>();

    private final Map<String, IntegerLogEntry> integerEntries = 
        new HashMap<>();
    
    private final Map<String, StringLogEntry> stringEntries =
        new HashMap<>();

    // Tracks when each measurement was last recorded
    private final Map<String, Double> lastLogged =
        new HashMap<>();
    
    public TelemetryManager(TelemetryConfig config) {
        this.config = config;

        // DataLogManager.start() must be called before
        // constructing this manager.
        log = DataLogManager.getLog();

    }

    public void registerSubsystem(TelemetrySubsystem subsystem) {
        if (subsystem == null) {
            throw new IllegalArgumentException(
                "Telemetry subsystem cannot be null."
            );
        }

        subsystems.add(subsystem);
    }

    public void publishAll() {
        for (TelemetrySubsystem subsystem : subsystems) {
            subsystem.publishTelemetry(this);
        }
    }

    private boolean canLog() {

        if (!config.isLoggingEnabled()) {
            return false;
        }

        if (!config.isLogWhenDisabled() && !DriverStation.isEnabled()) {
            return false;
        }

        return true;
    }

    // Determine whether a measurement is due
    private boolean shouldLog(String key) {

        double currentTime = Timer.getFPGATimestamp();

        double previousTime =
            lastLogged.getOrDefault(key, -1.0);
        
        if (previousTime < 0 ||
            currentTime - previousTime >= 1.0 / config.getFrequencyHz()) {

            lastLogged.put(key, currentTime);
            return true;
        }

        return false;
    }

    // Record a double measurement
    public void logDouble(String key, double value) {

        if(!canLog() || !shouldLog(key)) {
            return;
        }

        DoubleLogEntry entry = doubleEntries.computeIfAbsent(
            key,
            name -> new DoubleLogEntry(log, name)
        );

        entry.append(value);
    }

    // Record a boolean measurement
    public void logBoolean(String key, boolean value) {

        if(!canLog() || !shouldLog(key)) {
            return;
        }

        BooleanLogEntry entry = booleanEntries.computeIfAbsent(
            key,
            name -> new BooleanLogEntry(log, name)
        );

        entry.append(value);
    }

    // Record an integer measurement
    public void logInteger(String key, long value) {
        
        if(!canLog() || !shouldLog(key)) {
            return;
        }

        IntegerLogEntry entry = integerEntries.computeIfAbsent(
            key,
            name -> new IntegerLogEntry(log, name)
        );

        entry.append(value);
    }

    // Record a string measurement
    public void logString(String key, String value) {

        if(!canLog() || !shouldLog(key)) {
            return;
        }

        StringLogEntry entry = stringEntries.computeIfAbsent(
            key,
            name -> new StringLogEntry(log, name)
        );

        entry.append(value);
    }

    // Record an important event
    public void logEvent(String subsystem, String event) {

        if(!canLog()) {
            return;
        }
        
        String key = "/Events/" + subsystem;

        StringLogEntry entry = stringEntries.computeIfAbsent(
            key,
            name -> new StringLogEntry(log, name)
        );

        entry.append(event);
    }
}