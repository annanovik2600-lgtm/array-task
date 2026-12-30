package com.example.arraytask.comparator;

import com.example.arraytask.entity.IntArray;

import java.util.Comparator;

public class CountComparator implements Comparator<IntArray> {
    @Override
    public int compare (IntArray first, IntArray second){
        int[] firstNumbers = first.getNumbers();
        int[] secondNumbers = second.getNumbers();
        return Integer.compare(firstNumbers.length, secondNumbers.length);
    }
}
