package com.stockprediction.marketdata.angleone.dto;

import java.time.LocalDateTime;

public record CandleResponse(
        LocalDateTime timestamp,
        double open,
        double high,
        double low,
        double close,
        long volume
) {}