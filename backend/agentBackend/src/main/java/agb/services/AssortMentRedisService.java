package agb.services;

import agb.config.RedisConfig;
import agb.entity.AssortItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

@Service
public class AssortMentRedisService {

    private static final Duration HISTORY_TTL = Duration.ofHours(25);
    private static final Duration TODAY_TTL = Duration.ofHours(25);


    private RedisTemplate<String,Object> redisTemplate;

    public void saveHistoricalBaseLine(LocalDate runDate, int days, List<AssortItem> items){
        String key = "assortment:history:" + runDate+":"+days+"d";
        redisTemplate.opsForValue().set(key,items,HISTORY_TTL);
    }

    public void saveCurrentDayData(LocalDate date,List<AssortItem> items){
        String key = "assortment:today"+date;
        redisTemplate.opsForValue().set(key,items,TODAY_TTL);
    }

}
