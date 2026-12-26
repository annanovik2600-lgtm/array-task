package com.example.arraytask.parser.impl;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import com.example.arraytask.parser.LineParser;
import org.junit.jupiter.api.Test;

public class LineParserImplTest {
    @Test
    void parseLineReturnsNumbers() {
        LineParser parser = new LineParserImpl();

        int[] actual = parser.parseLine(" 5, 2 - 8 ");

        assertArrayEquals(new int[] {5, 2, 8}, actual);
    }
}
