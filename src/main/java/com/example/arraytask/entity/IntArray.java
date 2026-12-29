package com.example.arraytask.entity;

import com.example.arraytask.exception.ArrayException;
import java.util.Arrays;

public class IntArray {
    private final long id;
    private final String name;
    private final int[] numbers;

    public IntArray(long id, String name, int[] numbers) {
        this.id = id;
        this.name = name;
        this.numbers = numbers.clone();
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int[] getNumbers() {
        return numbers.clone();
    }

    public void setElement(int index, int value) throws ArrayException{
        if(index < 0 || index >= numbers.length) {
            throw new ArrayException("Wrong index: " + index);
        }
        numbers[index] = value;
    }

    @Override
    public String toString() {
        return "IntArray id=" + id + ", name=" + name + " " + Arrays.toString(numbers);
    }
}
