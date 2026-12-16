package com.masantello.designpatterns.structuralpatterns.facade;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QuickSort implements Sorter {

    private static final Logger logger = LoggerFactory.getLogger(QuickSort.class);

    @Override
    public void sort() {
        logger.info("Quick sort...");
    }
}
