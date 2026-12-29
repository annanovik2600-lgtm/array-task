package com.example.arraytask.service.impl;
import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArraySortService;


public class InsertionSortServiceImpl implements ArraySortService {
    @Override
    public IntArray sort(IntArray array) {
        int[] numbers = array.getNumbers();
        for (int i = 1; i < numbers.length; i++) {
            int current = numbers[i];
            int j = i -1;
            while (j >= 0 && numbers[j] > current) {
                numbers[j + 1] = numbers[j];
                j--;
            }
            numbers[j + 1] = current;
        }
        return new IntArray(array.getId(), array.getName(), numbers);
    }

}
