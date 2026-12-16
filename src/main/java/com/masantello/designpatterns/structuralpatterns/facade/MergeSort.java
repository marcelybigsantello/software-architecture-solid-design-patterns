package com.masantello.designpatterns.structuralpatterns.facade;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MergeSort implements Sorter {

    private static final Logger logger = LoggerFactory.getLogger(MergeSort.class);

    @Override
    public void sort() {
        logger.info("Merge Sort...");
    }
}
