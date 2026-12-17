package com.masantello.designpatterns.structuralpatterns.adapter.exercise;

public class App {

    public static void main(String[] args) {
        CsvParser realEstateParser = new RealEstateDataParser();
        CsvParser machineLearningParser = new MachineLearningDataParser();
        CsvParser stockMarketParser = new StockMarketDataParserAdapter(new StockMarketDataParser());

        realEstateParser.parseCsvFiles();
        machineLearningParser.parseCsvFiles();
        stockMarketParser.parseCsvFiles();
    }
}
