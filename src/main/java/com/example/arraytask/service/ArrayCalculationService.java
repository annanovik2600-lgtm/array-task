package com.example.arraytask.service;

import com.example.arraytask.entity.IntArray;
import java.util.Optional;

public interface ArrayCalculationService {

    Optional<Integer> findMin(IntArray array);

    Optional<Integer> findMax(IntArray array);

    Optional<Integer> findSum(IntArray array);

    Optional<Double> findAverage(IntArray array);
}
