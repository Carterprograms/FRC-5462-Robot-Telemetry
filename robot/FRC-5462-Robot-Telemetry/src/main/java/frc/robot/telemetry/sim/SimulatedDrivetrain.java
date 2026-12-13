package frc.robot.telemetry.sim;

import frc.robot.telemetry.TelemetryManager;
import frc.robot.telemetry.TelemetryPaths;
import frc.robot.telemetry.TelemetrySubsystem;

public class SimulatedDrivetrain implements TelemetrySubsystem {
    
    private double leftVelocity = 0.0;
    private double rightVelocity = 0.0;
    private double heading = 0.0;

    @Override
    public String getTelemetryName() {
        return "Drivetrain";
    }

    @Override
    public void publishTelemetry(TelemetryManager telemetry) {

        // Simulated sensor values
        leftVelocity += 0.05;
        rightVelocity += 0.04;
        heading += 0.1;

        double averageVelocity = (leftVelocity + rightVelocity) / 2.0;

        telemetry.logDouble(
            TelemetryPaths.of("Drivetrain", "LeftMotor", "Velocity"),
            leftVelocity
        );

        telemetry.logDouble(
            TelemetryPaths.of("Drivetrain", "RightMotor", "Velocity"),
            rightVelocity
        );

         telemetry.logDouble(
            TelemetryPaths.of("Drivetrain", "Gyro", "Heading"),
            heading
        );

        telemetry.logDouble(
            TelemetryPaths.of("Drivetrain", "Drive", "AverageVelocity"),
            averageVelocity
        );

    }
}
