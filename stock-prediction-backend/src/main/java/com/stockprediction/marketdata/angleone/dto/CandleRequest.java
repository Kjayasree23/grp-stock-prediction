package com.stockprediction.marketdata.angleone.dto;

public record CandleRequest(
        String exchange,
        String symbolToken,
        String interval,
        String fromDate,
        String toDate
) {}