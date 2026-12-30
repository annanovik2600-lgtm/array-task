package com.example.arraytask.specification.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArrayCalculationService;
import com.example.arraytask.service.impl.ArrayCalculationServiceImpl;
import com.example.arraytask.specification.ArraySpecification;
import java.util.Optional;

public class AverageRangeSpecification implements ArraySpecification {
    private final double from;
    private final double to;

    public AverageRangeSpecification(double from, double to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public boolean isSatisfiedBy(IntArray array) {
        ArrayCalculationService service = new ArrayCalculationServiceImpl();
        Optional<Double> average = service.findAverage(array);
        return average.isPresent() && average.get() >= from && average.get() <= to;
    }
}