package com.example.arraytask.specification.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArrayCalculationService;
import com.example.arraytask.service.impl.ArrayCalculationServiceImpl;
import com.example.arraytask.specification.ArraySpecification;
import java.util.Optional;

public class MinRangeSpecification implements ArraySpecification {
    private final int from;
    private final int to;

    public MinRangeSpecification(int from, int to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public boolean isSatisfiedBy(IntArray array) {
        ArrayCalculationService service = new ArrayCalculationServiceImpl();
        Optional<Integer> min = service.findMin(array);
        return min.isPresent() && min.get() >= from && min.get() <= to;
    }
}