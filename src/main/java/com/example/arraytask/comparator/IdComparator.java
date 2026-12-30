package com.example.arraytask.comparator;

import com.example.arraytask.entity.IntArray;
import java.util.Comparator;

import java.util.Comparator;

public class IdComparator implements Comparator<IntArray> {
    @Override
    public int compare(IntArray first, IntArray second){
        return Long.compare(first.getId(), second.getId());
    }
}
