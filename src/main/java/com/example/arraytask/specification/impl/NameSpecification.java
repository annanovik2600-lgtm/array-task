package com.example.arraytask.specification.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.specification.ArraySpecification;

public class NameSpecification implements ArraySpecification {
    private final String name;

    public NameSpecification(String name){
        this.name = name;
    }

    @Override
    public boolean isSatisfiedBy(IntArray array) {
        String actualName = array.getName();
        return actualName.compareTo(name) == 0;
    }
}
