package com.example.arraytask.factory.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.exception.ArrayException;
import com.example.arraytask.factory.ArrayFactory;

public class IntArrayFactory implements ArrayFactory{

    @Override
    public IntArray createArray(int[] numbers) throws ArrayException {
        if (numbers == null) {
            throw new ArrayException("Numbers are null");
        }
        return new IntArray(numbers);
    }
}
