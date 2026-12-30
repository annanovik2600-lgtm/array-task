package com.example.arraytask.specification.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArrayCalculationService;
import com.example.arraytask.service.impl.ArrayCalculationServiceImpl;
import com.example.arraytask.specification.ArraySpecification;
import java.util.Optional;

import java.util.Optional;

public class SumGreaterSpecification implements ArraySpecification {
    private final int limit;

    public SumGreaterSpecification(int limit){
        this.limit = limit;
    }

    @Override
    public boolean isSatisfiedBy(IntArray array){
        ArrayCalculationService service = new ArrayCalculationServiceImpl();
        Optional<Integer> sum = service.findSum(array);
        return sum.isPresent() && sum.get() > limit;
    }
}
