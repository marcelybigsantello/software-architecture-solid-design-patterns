package com.masantello.designpatterns.structuralpatterns.facade;

// Facade
public class SortingManager {

    private final Sorter bubbleSort;
    private final Sorter quickSort;
    private final Sorter mergeSort;

    public SortingManager() {
        this.bubbleSort = new BubbleSort();
        this.quickSort = new QuickSort();
        this.mergeSort = new MergeSort();
    }

    public void doBubbleSort() {
        this.bubbleSort.sort();
    }

    public void doMergeSort() {
        this.mergeSort.sort();
    }

    public void doQuickSort() {
        this.quickSort.sort();
    }
}
