package backend.agentBackend.repository;

import backend.agentBackend.entity.AssortItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AssortmentRepo extends JpaRepository<AssortItem,Long> {
    @Query("""
            SELECT a FROM AssortItem a
            WHERE a.snapshotDate >= :startDate
              AND a.capturedAt <= :now
            ORDER BY a.snapshotDate ASC, a.capturedAt ASC
            """)
    List<AssortItem> findLast30DaysIncludingToday(
            @Param("startDate") LocalDate startDate,
            @Param("now") LocalDateTime now
    );
}
