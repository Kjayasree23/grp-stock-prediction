
package com.stockprediction.marketdata.angleone.controller;

import com.stockprediction.marketdata.angleone.service.AngleoneAuthService;
import com.stockprediction.marketdata.angleone.service.AngleoneAuthService.TokenSet;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/angelone")
public class AngleoneAuthController {

    private final AngleoneAuthService authService;

    public AngleoneAuthController(AngleoneAuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login() {

        TokenSet tokens = authService.login();

        return ResponseEntity.ok(Map.of(
                "message", "Angel One authentication successful",
                "jwtReceived", tokens.jwtToken() != null
                        && !tokens.jwtToken().isBlank(),
                "refreshTokenReceived", tokens.refreshToken() != null
                        && !tokens.refreshToken().isBlank(),
                "feedTokenReceived", tokens.feedToken() != null
                        && !tokens.feedToken().isBlank()
        ));
    }
}
