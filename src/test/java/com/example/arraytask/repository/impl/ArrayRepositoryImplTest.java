package com.example.arraytask.repository.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.repository.ArrayRepository;
import org.junit.jupiter.api.Test;

public class ArrayRepositoryImplTest {

    @Test
    void removeByIdDeletesArray() {
        ArrayRepository repository = new ArrayRepositoryImpl();
        repository.add(new IntArray(1, "test", new int[] {1, 2}));

        repository.removeById(1);
        assertTrue(repository.findById(1).isEmpty());

    }
}
