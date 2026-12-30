package com.example.arraytask.reader.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.arraytask.exception.ArrayException;
import com.example.arraytask.reader.ArrayFileReader;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;

public class ArrayFileReaderImplTest {
    @Test
    void readLinesReturnsAllLines() throws ArrayException {
        ArrayFileReader reader = new ArrayFileReaderImpl();

        List<String> actual = reader.readLines("data/reader-test.txt");

        assertAll(
                () -> assertEquals(2, actual.size()),
                () -> assertEquals("1 2 3", actual.get(0))
        );
    }
}
