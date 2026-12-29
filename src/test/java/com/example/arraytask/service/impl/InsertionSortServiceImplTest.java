package com.example.arraytask.service.impl;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArraySortService;
import org.junit.jupiter.api.Test;

class InsertionSortServiceImplTest {

    @Test
    void sortPutsNumbersInAscendingOrder() {
        ArraySortService service = new InsertionSortServiceImpl();
        IntArray array = new IntArray(1, "test", new int[] {5, 2, 8, 1});
        IntArray actual = service.sort(array);
        assertArrayEquals(new int[] {1, 2, 5, 8}, actual.getNumbers());
    }
}