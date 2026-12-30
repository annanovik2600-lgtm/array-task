package com.example.arraytask.specification.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.arraytask.entity.IntArray;
import org.junit.jupiter.api.Test;

class ArraySpecificationTest {
    private static final IntArray ARRAY = new IntArray(1, "test", new int[] {2, 4, 9});

    @Test
    void idMatches() {
        assertTrue(new IdSpecification(1).isSatisfiedBy(ARRAY));
    }

    @Test
    void sumIsInRange() {
        assertTrue(new SumRangeSpecification(10, 20).isSatisfiedBy(ARRAY));
    }

    @Test
    void minIsInRange() {
        assertTrue(new MinRangeSpecification(1, 3).isSatisfiedBy(ARRAY));
    }

    @Test
    void maxIsInRange() {
        assertTrue(new MaxRangeSpecification(9, 9).isSatisfiedBy(ARRAY));
    }

    @Test
    void averageIsInRange() {
        assertTrue(new AverageRangeSpecification(4.5, 5.5).isSatisfiedBy(ARRAY));
    }

    @Test
    void countIsInRange() {
        assertTrue(new CountRangeSpecification(3, 3).isSatisfiedBy(ARRAY));
    }

    @Test
    void sumOutOfRangeIsRejected() {
        assertFalse(new SumRangeSpecification(100, 200).isSatisfiedBy(ARRAY));
    }
}