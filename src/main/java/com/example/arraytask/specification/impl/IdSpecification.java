package com.example.arraytask.specification.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.specification.ArraySpecification;

public class IdSpecification implements ArraySpecification {
    private final long id;

    public IdSpecification(long id){
        this.id = id;
    }

    @Override
    public boolean isSatisfiedBy(IntArray array) {
        return array.getId() == id;
    }
}
