package frc.robot.telemetry;

public interface TelemetrySubsystem {
    
    /**
     * Returns the name of this subsystem.
     */
    String getTelemetryName();

    /**
     * Publishes this subsystem's telemetry measurements.
     */
    void publishTelemetry(TelemetryManager telemetry);
}