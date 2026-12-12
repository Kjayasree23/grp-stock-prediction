
package com.stockprediction.marketdata.angleone.service;

import com.stockprediction.marketdata.angleone.config.NetworkConfig;
import com.stockprediction.marketdata.angleone.dto.CandleResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AngleoneCandleService {

    private final RestClient restClient;
    private final AngleoneTokenService tokenService;
    private final NetworkConfig networkConfig;

    public AngleoneCandleService(
            RestClient.Builder builder,
            AngleoneTokenService tokenService,
            NetworkConfig networkConfig,
            @Value("${angle-one.api-key}") String apiKey) {

        this.restClient = builder
                .baseUrl("https://apiconnect.angelone.in")
                .build();

        this.tokenService = tokenService;
        this.networkConfig = networkConfig;
        this.apiKey = apiKey;
    }

    private final String apiKey;

    public List<CandleResponse> getHistoricalCandles(
            String exchange,
            String symbolToken,
            String interval,
            String fromDate,
            String toDate) {

        String jwt = tokenService.getJwtToken();

        if (jwt == null || jwt.isBlank()) {
            throw new IllegalStateException(
                    "Please authenticate with Angel One first");
        }

        Map<String, String> requestBody = Map.of(
                "exchange", exchange,
                "symboltoken", symbolToken,
                "interval", interval,
                "fromdate", fromDate,
                "todate", toDate
        );

        Map response = restClient.post()
                .uri("/rest/secure/angelbroking/historical/v1/getCandleData")
                .header("Authorization", "Bearer " + jwt)
                .header("X-PrivateKey", apiKey)
                .header("X-UserType", "USER")
                .header("X-SourceID", "WEB")
                .header("X-MACAddress", networkConfig.getMacAddress())
                .header("Accept", "application/json")
                .body(requestBody)
                .retrieve()
                .body(Map.class);

        if (response == null || !Boolean.TRUE.equals(response.get("status"))) {
            throw new IllegalStateException(
                    "Failed to fetch historical candle data: " + response);
        }

        List<List<?>> rawCandles =
                (List<List<?>>) response.get("data");

        List<CandleResponse> candles = new ArrayList<>();

        for (List<?> row : rawCandles) {
            candles.add(new CandleResponse(
                    OffsetDateTime.parse(row.get(0).toString())
                            .toLocalDateTime(),
                    Double.parseDouble(row.get(1).toString()),
                    Double.parseDouble(row.get(2).toString()),
                    Double.parseDouble(row.get(3).toString()),
                    Double.parseDouble(row.get(4).toString()),
                    Long.parseLong(row.get(5).toString())
            ));
        }

        return candles;
    }
}
