package com.example.arraytask.service.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArrayCalculationService;
import java.util.Optional;

public class ArrayCalculationServiceImpl implements ArrayCalculationService {

    @Override
    public Optional<Integer> findMin(IntArray array) {
        int[] numbers = array.getNumbers();

        if(numbers.length == 0) {
            return Optional.empty();
        }

        int min = numbers[0];

        for(int number : numbers) {
            if(number < min) {
                min = number;
            }
        }
        return Optional.of(min);
    }

    @Override
    public Optional<Integer> findMax(IntArray array) {
        int[] numbers = array.getNumbers();

        if(numbers.length == 0) {
            return Optional.empty();
        }

        int max = numbers[0];

        for(int number : numbers) {
            if(number > max) {
                max = number;
            }
        }
        return Optional.of(max);
    }

    @Override
    public Optional<Integer> findSum(IntArray array) {
        int[] numbers = array.getNumbers();

        if(numbers.length == 0) {
            return Optional.empty();
        }

        int sum = 0;

        for(int number : numbers) {
            sum += number;
        }
        return Optional.of(sum);
    }

    @Override
    public Optional<Double> findAverage(IntArray array) {
        Optional<Integer> sum = findSum(array);
        if (sum.isEmpty()) {
            return Optional.empty();
        }

        int[] numbers = array.getNumbers();

        double average = (double) sum.get() / numbers.length;
        return Optional.of(average);
    }


}
