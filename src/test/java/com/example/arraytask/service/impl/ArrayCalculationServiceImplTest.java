package com.example.arraytask.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArrayCalculationService;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;


class ArrayCalculationServiceImplTest {
    private static final int[] NUMBERS = {5, 2, 8};

    private final ArrayCalculationService service = new ArrayCalculationServiceImpl();

    @Test
    void findMinReturnsSmallestNumber() {
        Optional<Integer> actual = service.findMin(new IntArray(1, "test", NUMBERS));
        assertEquals(2, actual.get());
    }

    @Test
    void findMaxReturnsLargestNumber() {
        Optional<Integer> actual = service.findMax(new IntArray(1, "test", NUMBERS));
        assertEquals(8, actual.get());
    }

    @Test
    void findSumReturnsTotal() {
        Optional<Integer> actual = service.findSum(new IntArray(1, "test", NUMBERS));
        assertEquals(15, actual.get());
    }

    @Test
    void findAverageReturnsMean() {
        Optional<Double> actual = service.findAverage(new IntArray(1, "test", NUMBERS));
        double average = actual.get();
        assertEquals(5.0, average, 0.001);
    }

    @Test
    void findMinReturnsEmptyForEmptyArray() {
        Optional<Integer> actual = service.findMin(new IntArray(1, "test", new int[0]));
        assertTrue(actual.isEmpty());
    }
}
