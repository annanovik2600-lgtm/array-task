package com.example.arraytask.specification.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.specification.ArraySpecification;

public class CountRangeSpecification implements ArraySpecification {
    private final int from;
    private final int to;

    public CountRangeSpecification(int from, int to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public boolean isSatisfiedBy(IntArray array) {
        int[] numbers = array.getNumbers();
        return numbers.length >= from && numbers.length <= to;
    }
}