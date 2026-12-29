package com.example.arraytask.factory.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.exception.ArrayException;
import com.example.arraytask.factory.ArrayFactory;

public class IntArrayFactory implements ArrayFactory{
    private long nextID = 1;

    @Override
    public IntArray createArray(int[] numbers) throws ArrayException {
        if (numbers == null) {
            throw new ArrayException("Array is null");
        }
        long id = nextID++;
        return new IntArray(id, "array-" + id, numbers);
    }
}
