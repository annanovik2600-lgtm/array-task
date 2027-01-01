package com.example.arraytask.repository.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.arraytask.comparator.CountComparator;
import com.example.arraytask.entity.IntArray;
import com.example.arraytask.repository.ArrayRepository;
import com.example.arraytask.specification.impl.IdSpecification;
import com.example.arraytask.specification.impl.NameSpecification;
import com.example.arraytask.specification.impl.SumGreaterSpecification;
import java.util.List;
import org.junit.jupiter.api.Test;

class ArrayRepositoryImplTest {

    @Test
    void removeByIdReturnsTrueForExistingId() {
        ArrayRepository repository = new ArrayRepositoryImpl();
        repository.add(new IntArray(1, "test", new int[] {1, 2}));

        boolean actual = repository.removeById(1);

        assertTrue(actual);
    }

    @Test
    void removeByIdReturnsFalseForUnknownId() {
        ArrayRepository repository = new ArrayRepositoryImpl();

        boolean actual = repository.removeById(5);

        assertFalse(actual);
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
    void queryByStreamFindsById() {
        ArrayRepository repository = new ArrayRepositoryImpl();
        IntArray array = new IntArray(1, "test", new int[] {1, 2});
        repository.add(array);

        List<IntArray> actual = repository.queryByStream(new IdSpecification(1));

        assertEquals(List.of(array), actual);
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