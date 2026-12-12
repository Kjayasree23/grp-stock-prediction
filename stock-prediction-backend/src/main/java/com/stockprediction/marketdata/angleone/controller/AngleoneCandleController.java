
package com.stockprediction.marketdata.angleone.controller;

import com.stockprediction.marketdata.angleone.dto.CandleRequest;
import com.stockprediction.marketdata.angleone.dto.CandleResponse;
import com.stockprediction.marketdata.angleone.service.AngleoneCandleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/angelone")
public class AngleoneCandleController {

    private final AngleoneCandleService candleService;

    public AngleoneCandleController(
            AngleoneCandleService candleService) {
        this.candleService = candleService;
    }

    @PostMapping("/historical-candles")
    public List<CandleResponse> getHistoricalCandles(
            @RequestBody CandleRequest request) {

        return candleService.getHistoricalCandles(
                request.exchange(),
                request.symbolToken(),
                request.interval(),
                request.fromDate(),
                request.toDate()
        );
    }
}
