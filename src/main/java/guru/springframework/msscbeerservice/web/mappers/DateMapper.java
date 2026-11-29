package guru.springframework.msscbeerservice.web.mappers;

import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

/**
 * Created by jt on 2019-05-25.
 */
@Component
public class DateMapper {
    /*
     * Timestamp (ts) — это устаревший тип из java.sql для хранения даты и времени в базе
     * данных (JPA-сущность Beer), который не хранит явное смещение часового пояса, тогда как
     * OffsetDateTime — это современный тип из java.time для JSON и REST API (BeerDto),
     * который всегда содержит точное смещение от UTC (например, +00:00), чтобы клиент и
     * сервер однозначно понимали момент времени.
     */
    public OffsetDateTime asOffsetDateTime(Timestamp ts){
        if (ts != null){
            return OffsetDateTime.of(ts.toLocalDateTime().getYear(), ts.toLocalDateTime().getMonthValue(),
                    ts.toLocalDateTime().getDayOfMonth(), ts.toLocalDateTime().getHour(), ts.toLocalDateTime().getMinute(),
                    ts.toLocalDateTime().getSecond(), ts.toLocalDateTime().getNano(), ZoneOffset.UTC);
        } else {
            return null;
        }
    }

    public Timestamp asTimestamp(OffsetDateTime offsetDateTime){
        if(offsetDateTime != null) {
            return Timestamp.valueOf(offsetDateTime.atZoneSameInstant(ZoneOffset.UTC).toLocalDateTime());
        } else {
            return null;
        }
    }
}
