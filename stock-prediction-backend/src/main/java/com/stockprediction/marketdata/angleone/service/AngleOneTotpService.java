package com.stockprediction.marketdata.angleone.service;

import dev.samstevens.totp.code.CodeGenerator;
import dev.samstevens.totp.code.DefaultCodeGenerator;
import dev.samstevens.totp.exceptions.CodeGenerationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AngleOneTotpService {

    private final CodeGenerator codegenerator;
    private final String totpSecret;

    public AngleOneTotpService(@Value("${angle-one.totp-secret}") String totpSecret) {
        this.totpSecret = totpSecret.trim();
        this.codegenerator = new DefaultCodeGenerator();
    }

    public String generateCurrentTotp() {

        long timeStep = System.currentTimeMillis() / 1000 / 30;

        try{
            return codegenerator.generate(totpSecret, timeStep);
        }catch (CodeGenerationException e){
            throw new RuntimeException("Failed to generate TOTP code", e);
        }
    }

}
