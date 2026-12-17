package com.masantello.designpatterns.structuralpatterns.adapter.exercise;

public class RealEstateDataParser implements CsvParser {

    @Override
    public void parseCsvFiles() {
        System.out.println("Parsing CSV files through Real State method");
    }
}
