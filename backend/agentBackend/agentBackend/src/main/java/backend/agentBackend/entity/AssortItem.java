package backend.agentBackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "daily_assortment_snapshot")
@AllArgsConstructor
@NoArgsConstructor
public class AssortItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false)
    private Long id;

    @Column(name = "snapshot_date")
    private LocalDateTime snapshotDate;

    @Column(name = "assortment_count")
    private Long assortmentCount;

    @Column(name = "captured_at")
    private LocalDateTime capturedAt;

}
