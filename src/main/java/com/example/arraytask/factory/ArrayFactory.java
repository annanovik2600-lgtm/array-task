package com.example.arraytask.factory;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.exception.ArrayException;

public interface ArrayFactory {
    IntArray createArray(int[] numbers) throws ArrayException;
}
