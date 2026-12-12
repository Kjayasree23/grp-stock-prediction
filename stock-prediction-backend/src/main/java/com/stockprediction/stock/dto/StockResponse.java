package com.stockprediction.stock.dto;

public class StockResponse {
    private Long id;
    private String symbol;
    private String companyName;
    private String exchange;
    private String instrumentToken;
    private Boolean active;

    public StockResponse(Long id, String symbol, String companyName, String exchange, String instrumentToken, Boolean active) {
        this.id = id;
        this.symbol = symbol;
        this.companyName = companyName;
        this.exchange = exchange;
        this.instrumentToken = instrumentToken;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getExchange() {
        return exchange;
    }

    public String getInstrumentToken() {
        return instrumentToken;
    }

    public Boolean getActive() {
        return active;
    }
}
