package com.example.arraytask.comparator;

import com.example.arraytask.entity.IntArray;

import java.util.Comparator;

public class FirstElementComparator implements Comparator<IntArray> {
    @Override
    public int compare(IntArray first, IntArray second){
        int[] firstNumbers = first.getNumbers();
        int[] secondNumbers = second.getNumbers();
        if (firstNumbers.length == 0 || secondNumbers.length == 0){
            return Integer.compare(firstNumbers.length, secondNumbers.length);
        }
        return Integer.compare(firstNumbers[0], secondNumbers[0]);
    }
}
