package com.example.arraytask.comparator;

import com.example.arraytask.entity.IntArray;

import java.util.Comparator;

public class NameComparator implements Comparator<IntArray> {
     @Override
    public int compare(IntArray first, IntArray second){
         String firstName = first.getName();
         String secondName = second.getName();
         return firstName.compareTo(secondName);
     }
}
