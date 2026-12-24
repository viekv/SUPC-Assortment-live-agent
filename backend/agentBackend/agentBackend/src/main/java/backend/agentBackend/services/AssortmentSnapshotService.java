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
public class AssortmentSnapshotService {

    private static final ZoneId APP_ZONE = ZoneId.of("Asia/Kolkata");

    @Autowired
    private AssortmentRepo assortmentRepo;

    //General query that fetches the data according to need.
    @Transactional(readOnly = true)
    public List<AssortItem> fetchLastDaysIncludingToday(int days) {
        int safeDays = Math.max(1, days);
        LocalDateTime now = LocalDateTime.now(APP_ZONE);
        LocalDate today = now.toLocalDate();
        LocalDate startDate = now.toLocalDate().minusDays(safeDays - 1L);
        return assortmentRepo.findLast30DaysIncludingToday(startDate, today,now);
    }


    //Scheduler that run on every day at 00:20 that populate the redis with past 29 days of data.
    @Scheduled(cron = "${app.snapshot.cron:0 20 0 * * *}", zone = "Asia/Kolkata")
    @Transactional(readOnly = true)
    public List<AssortItem> getLast30daysData(){
        int days = 30;
        LocalDateTime now = LocalDateTime.now(APP_ZONE);
        LocalDate today = now.toLocalDate();
        LocalDate st = now.toLocalDate().minusDays(days-1L);
        return assortmentRepo.findLast30DaysIncludingToday(st,today,now);
    }


    //Scheduler that runs in the interval of every 3 hours to get the current day data and populate the redis.
    @Scheduled(cron = "${app.snapshot.cron:0 20 */3 * * *}")
    @Transactional(readOnly = true)
    public List<AssortItem> getUpdatedData(){
       LocalDateTime now = LocalDateTime.now(APP_ZONE);
       LocalDate today = now.toLocalDate();
       return assortmentRepo.findCurrDayData(today,now);
    }
}
