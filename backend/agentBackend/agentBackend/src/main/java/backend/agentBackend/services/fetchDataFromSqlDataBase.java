package backend.agentBackend.services;

import backend.agentBackend.entity.AssortItem;
import backend.agentBackend.repository.AssortmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
public class fetchDataFromSqlDataBase {

    private static final ZoneId APP_ZONE = ZoneId.of("Asia/Kolkata");

    @Autowired
    private AssortmentRepo assortmentRepo;

    @Scheduled(cron = "${app.snapshot.cron: 0 5 14 * * *}",zone = "Asia/Kolkata")
    @Transactional(readOnly = true)
    public List<AssortItem> fetchLast30DaysDataIncludingToday(){

        LocalDate stDate = LocalDate.now(APP_ZONE).minusDays(29);
        LocalDateTime now = LocalDateTime.now(APP_ZONE);

        return assortmentRepo.findLast30DaysIncludingToday(stDate,now);
    }

}
