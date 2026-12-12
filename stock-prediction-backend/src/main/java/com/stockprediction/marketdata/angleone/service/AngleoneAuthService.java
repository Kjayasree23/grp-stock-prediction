
package com.stockprediction.marketdata.angleone.service;

import com.stockprediction.marketdata.angleone.config.NetworkConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class AngleoneAuthService {

    private static final String LOGIN_URL =
            "https://apiconnect.angelone.in";

    private final RestClient restClient;
    private final AngleOneTotpService totpService;
    private final NetworkConfig networkConfig;
    private final AngleoneTokenService tokenService;

    private final String apiKey;
    private final String clientCode;
    private final String pin;
    private final String localIp;
    private final String publicIp;

    public AngleoneAuthService(
            RestClient.Builder restClientBuilder,
            AngleOneTotpService totpService,
            NetworkConfig networkConfig,
            @Value("${angle-one.api-key}") String apiKey,
            @Value("${angle-one.client-code}") String clientCode,
            @Value("${angle-one.pin}") String pin,
            @Value("${angle-one.local-ip}") String localIp,
            @Value("${angle-one.public-ip}") String publicIp,
            AngleoneTokenService tokenService) {

        restClient = restClientBuilder.baseUrl(LOGIN_URL).build();
        this.totpService = totpService;
        this.apiKey = apiKey;
        this.clientCode = clientCode;
        this.pin = pin;
        this.localIp = localIp;
        this.publicIp = publicIp;
        this.networkConfig = networkConfig;
        this.tokenService = tokenService;
    }

    public TokenSet login() {

        String totp = totpService.generateCurrentTotp();

        Map<String, String> requestBody = Map.of(
                "clientcode", clientCode,
                "password", pin,
                "totp", totp
        );

        LoginResponse response = restClient.post()
                .uri("/rest/auth/angelbroking/user/v1/loginByPassword")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("X-UserType", "USER")
                .header("X-SourceID", "WEB")
                .header("X-ClientLocalIP", localIp)
                .header("X-ClientPublicIP", publicIp)
                .header("X-MACAddress", networkConfig.getMacAddress())
                .header("X-PrivateKey", apiKey)
                .body(requestBody)
                .retrieve()
                .body(LoginResponse.class);

        if (response == null || !response.status()
                || response.data() == null) {
            throw new IllegalStateException(
                    "Angel One authentication failed");
        }

        TokenSet tokens = new TokenSet(
                response.data().jwtToken(),
                response.data().refreshToken(),
                response.data().feedToken()
        );

        tokenService.saveTokens(
                tokens.jwtToken(),
                tokens.refreshToken(),
                tokens.feedToken()
        );

        return tokens;
    }

    private record LoginResponse(
            boolean status,
            String message,
            String errorcode,
            LoginData data) {
    }

    private record LoginData(
            String jwtToken,
            String refreshToken,
            String feedToken) {
    }

    public record TokenSet(
            String jwtToken,
            String refreshToken,
            String feedToken) {
    }
}
