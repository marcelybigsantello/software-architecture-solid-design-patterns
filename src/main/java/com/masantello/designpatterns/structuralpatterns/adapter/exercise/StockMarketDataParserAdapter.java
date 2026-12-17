package com.masantello.designpatterns.structuralpatterns.adapter.exercise;

public class StockMarketDataParserAdapter implements CsvParser{

    private final StockMarketDataParser stockMarketDataParser;

    public StockMarketDataParserAdapter(StockMarketDataParser stockMarketDataParser) {
        this.stockMarketDataParser = stockMarketDataParser;
    }

    @Override
    public void parseCsvFiles() {
        this.stockMarketDataParser.parseXmlFiles();
    }
}
