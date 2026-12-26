package com.example.arraytask.validator.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.arraytask.validator.LineValidator;
import org.junit.jupiter.api.Test;

public class LineValidatorImplTest {
    private final LineValidator validator = new LineValidatorImpl();

    @Test
    void isValidAcceptsNumbersWithDashes(){
        boolean actual = validator.isValid("1 - 2 - 3");
        assertTrue(actual);
    }

    void isValidRejectsLetters(){
        boolean actual = validator.isValid("1y1 21 32");
        assertFalse(actual);
    }

    void isValidRejectsEmptyLine(){
        boolean actual = validator.isValid("");
        assertFalse(actual);
    }
}
