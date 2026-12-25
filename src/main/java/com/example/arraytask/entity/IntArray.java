package com.example.arraytask.entity;

import java.util.Arrays;

public class IntArray {
    private final int[] numbers;

    public IntArray(int[] numbers) {
        this.numbers = numbers.clone();
    }

    public int[] getNumbers() {
        return numbers.clone();
    }

    @Override
    public String toString() {
        return "IntArray" + Arrays.toString(numbers);
    }
}
