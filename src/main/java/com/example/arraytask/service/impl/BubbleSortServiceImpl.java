package com.example.arraytask.service.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArraySortService;

public class BubbleSortServiceImpl implements ArraySortService {

    @Override
    public IntArray sort(IntArray array){
        int[] numbers = array.getNumbers();
        for(int i = 0; i < numbers.length - 1; i++) {
            for(int j = 0; j < numbers.length - 1 - i; j++){
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j + 1];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
        return new IntArray(array.getId(), array.getName(), numbers);
    }
}
