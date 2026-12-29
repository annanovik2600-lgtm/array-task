package com.example.arraytask.entity;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.arraytask.exception.ArrayException;
import org.junit.jupiter.api.Test;

public class IntArrayTest {
    private static final int[] NUMBERS = {3, 1, 2};

    @Test
    void getNumbersReturnsCopy(){
        IntArray array = new IntArray(1, "test", NUMBERS);
        array.getNumbers()[0] = 100;
        assertArrayEquals(NUMBERS, array.getNumbers());
    }

    @Test
    void setElementChangesNumber () throws ArrayException {
        IntArray array = new IntArray(1, "test", NUMBERS);

        array.setElement(0, 100);
        assertEquals(100, array.getNumbers()[0]);
    }
}
