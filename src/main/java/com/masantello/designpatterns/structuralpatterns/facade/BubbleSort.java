package com.masantello.designpatterns.structuralpatterns.facade;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BubbleSort implements Sorter {

    private static final Logger logger = LoggerFactory.getLogger(BubbleSort.class);

    @Override
    public void sort() {
        logger.info("Bubble sort...");
    }
}
