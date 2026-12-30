package com.example.arraytask.repository.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.repository.ArrayRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.example.arraytask.specification.impl.SumGreaterSpecification;
import com.example.arraytask.specification.impl.NameSpecification;
import com.example.arraytask.comparator.CountComparator;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertAll;

public class ArrayRepositoryImplTest {

    @Test
    void removeByIdDeletesArray() {
        ArrayRepository repository = new ArrayRepositoryImpl();
        repository.add(new IntArray(1, "test", new int[] {1, 2}));

        repository.removeById(1);
        assertTrue(repository.findById(1).isEmpty());
    }

    @Test
    void queryFindsArraysWithBigSum() {
        ArrayRepository repository = new ArrayRepositoryImpl();
        repository.add(new IntArray(1, "small", new int[] {1, 2}));
        repository.add(new IntArray(2, "big", new int[] {10, 20}));

        List<IntArray> actual = repository.query(new SumGreaterSpecification(10));

        assertAll(
                () -> assertEquals(1, actual.size()),
                () -> {
                    IntArray found = actual.get(0);
                    assertEquals(2, found.getId());
                }
        );
    }

    @Test
    void queryFindsArrayByName() {
        ArrayRepository repository = new ArrayRepositoryImpl();
        repository.add(new IntArray(1, "first", new int[] {1}));
        repository.add(new IntArray(2, "second", new int[] {2}));

        List<IntArray> actual = repository.query(new NameSpecification("second"));

        assertAll(
                () -> assertEquals(1, actual.size()),
                () -> {
                    IntArray found = actual.get(0);
                    assertEquals("second", found.getName());
                }
        );

    }

    @Test
    void sortPutsShorterArrayFirst() {
        ArrayRepository repository = new ArrayRepositoryImpl();
        repository.add(new IntArray(1, "long", new int[] {1, 2, 3}));
        repository.add(new IntArray(2, "short", new int[] {5}));

        List<IntArray> actual = repository.sort(new CountComparator());

        IntArray found = actual.get(0);
        assertEquals(2, found.getId());

    }
}
