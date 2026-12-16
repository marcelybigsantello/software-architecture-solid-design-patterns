package com.masantello.designpatterns.structuralpatterns.facade;

public class App {

    public static void main(String[] args) {
        SortingManager sortingManager = new SortingManager();
        sortingManager.doQuickSort();
        sortingManager.doBubbleSort();
        sortingManager.doMergeSort();
    }

}
