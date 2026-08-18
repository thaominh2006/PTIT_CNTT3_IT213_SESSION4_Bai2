package ra.edu.session4_bai2.dto;
import com.fasterxml.jackson.annotation.JsonProperty;

public record IncidentExtraction(
        @JsonProperty("driver_name") String driverName,
        @JsonProperty("location") String location,
        @JsonProperty("description") String description,
        @JsonProperty("severity") String severity
) {}
