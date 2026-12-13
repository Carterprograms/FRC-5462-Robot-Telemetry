package frc.robot.telemetry;

public final class TelemetryPaths {
   
    private TelemetryPaths(){
        // Utility Class
    }

    public static String of(
        String subsystem,
        String componet,
        String measurement
    ) {
        validate(subsystem);
        validate(componet);
        validate(measurement);

        return "/" + subsystem + "/" + componet + "/" + measurement;
    }

    private static void validate(String segment) {
        if (segment == null || segment.isBlank()) {
            throw new IllegalArgumentException(
                "Telemetry path segments cannot be null or blank."
            );
        }

        if (segment.contains("/")) {
            throw new IllegalArgumentException(
                "Telemetry path segments cannot contain '/'."
            );
        }
    }

}
