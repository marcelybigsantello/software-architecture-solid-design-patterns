package com.masantello.designpatterns.structuralpatterns.adapter.exercise;

public class MachineLearningDataParser implements CsvParser {

    @Override
    public void parseCsvFiles() {
        System.out.println("Parsing CSV files through Machine Learning method");
    }
}
