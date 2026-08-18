package ra.edu.session4_bai2.entity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
@Entity
@Table(name = "incident_reports")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IncidentReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Auto-generated ID, LLM tuyệt đối không được chạm vào

    @Column(nullable = false)
    private String driverName;

    @Column(nullable = false)
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String severity;

    @Column(nullable = false, updatable = false)
    private LocalDateTime reportedAt;

    private String internalStatus; // Trạng thái nghiệp vụ nội bộ (Pending, Resolved, v.v.)

    public IncidentReport(String driverName, String location, String description, String severity) {
        if (driverName == null || driverName.isBlank()) {
            throw new IllegalArgumentException("Tên tài xế không được để trống");
        }
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Địa điểm không được để trống");
        }

        this.driverName = driverName;
        this.location = location;
        this.description = description;
        this.severity = severity != null ? severity : "UNKNOWN";
        this.reportedAt = LocalDateTime.now();
        this.internalStatus = "PENDING"; // Giá trị mặc định an toàn
    }
}
