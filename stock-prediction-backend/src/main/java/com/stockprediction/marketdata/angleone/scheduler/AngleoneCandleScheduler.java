
package com.stockprediction.marketdata.angleone.scheduler;

import com.stockprediction.marketdata.angleone.dto.CandleResponse;
import com.stockprediction.marketdata.angleone.service.AngleoneCandleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class AngleoneCandleScheduler {

    private static final Logger log =
            LoggerFactory.getLogger(AngleoneCandleScheduler.class);

    private final AngleoneCandleService candleService;

    private static final String EXCHANGE = "BSE";
    private static final String SYMBOL_TOKEN = "500325";
    private static final String INTERVAL = "FIVE_MINUTE";

    private static final ZoneId ZONE =
            ZoneId.of("Asia/Kolkata");

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public AngleoneCandleScheduler(
            AngleoneCandleService candleService) {
        this.candleService = candleService;
    }

    @Scheduled(
            cron = "0 0/5 9-15 * * MON-FRI",
            zone = "Asia/Kolkata"
    )
    public void fetchCandlesAutomatically() {

        LocalDateTime now = LocalDateTime.now(ZONE);

        // Only run during the trading session.
        if (now.toLocalTime().isBefore(LocalTime.of(9, 20))
                || now.toLocalTime().isAfter(LocalTime.of(15, 30))) {
            return;
        }

        LocalDateTime toDate = now
                .withMinute((now.getMinute() / 5) * 5)
                .withSecond(0)
                .withNano(0);

        LocalDateTime fromDate = toDate.minusMinutes(5);

        List<CandleResponse> candles =
                candleService.getHistoricalCandles(
                        EXCHANGE,
                        SYMBOL_TOKEN,
                        INTERVAL,
                        fromDate.format(FORMATTER),
                        toDate.format(FORMATTER)
                );

        log.info("Fetched {} candles for BSE Reliance", candles.size());

        candles.forEach(candle -> log.info("Candle: {}", candle));
    }
}
