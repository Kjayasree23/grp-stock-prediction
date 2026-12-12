
package com.stockprediction.marketdata.angleone.service;

import org.springframework.stereotype.Service;

@Service
public class AngleoneTokenService {

    private String jwtToken;
    private String refreshToken;
    private String feedToken;

    public void saveTokens(
            String jwtToken,
            String refreshToken,
            String feedToken) {

        this.jwtToken = jwtToken;
        this.refreshToken = refreshToken;
        this.feedToken = feedToken;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getFeedToken() {
        return feedToken;
    }

    public boolean areTokensAvailable() {
        return jwtToken != null && !jwtToken.isBlank()
                && refreshToken != null && !refreshToken.isBlank()
                && feedToken != null && !feedToken.isBlank();
    }

    public void clearTokens() {
        jwtToken = null;
        refreshToken = null;
        feedToken = null;
    }
}
