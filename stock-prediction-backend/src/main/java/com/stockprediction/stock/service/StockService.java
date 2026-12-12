package com.stockprediction.stock.service;

import com.stockprediction.stock.repository.StockRepository;
import com.stockprediction.stock.dto.StockResponse;
import com.stockprediction.stock.entity.Stock;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockService {

    private final StockRepository stockRepository;

    public StockService(StockRepository stockRepository)
    {
        this.stockRepository = stockRepository;
    }

    public List<StockResponse> getAllStocks()
    {
        return stockRepository.findAll()
                .stream()
                .map(stock -> new StockResponse(
                        stock.getId(),
                        stock.getSymbol(),
                        stock.getCompanyName(),
                        stock.getExchange(),
                        stock.getInstrumentToken(),
                        stock.getActive()
                ))
                .toList();
    }

    public StockResponse getStockBySymbol(String symbol)
    {
        Stock stock = stockRepository.findBySymbol(symbol).orElse(null);
        if(stock == null)
        {
            return null;
        }
        return new StockResponse(
                stock.getId(),
                stock.getSymbol(),
                stock.getCompanyName(),
                stock.getExchange(),
                stock.getInstrumentToken(),
                stock.getActive()
        );
    }
}
