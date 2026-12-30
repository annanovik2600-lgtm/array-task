package com.example.arraytask.repository.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.repository.ArrayRepository;
import com.example.arraytask.specification.ArraySpecification;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ArrayRepositoryImpl implements ArrayRepository {
    private final List<IntArray> arrays = new ArrayList<>();

    @Override
    public void add(IntArray array){
        arrays.add(array);
    }

    @Override
    public void removeById(long id){
        for(int i = 0; i < arrays.size(); i++){
            IntArray array = arrays.get(i);
            if (array.getId() == id){
                arrays.remove(i);
                return;
            }
        }
    }

    @Override
    public Optional<IntArray> findById(long id){
        for (IntArray array : arrays){
            if(array.getId() == id){
                return Optional.of(array);
            }

        }
        return Optional.empty();
    }

    @Override
    public List<IntArray> findAll() {
        return new ArrayList<>(arrays);
    }

    @Override
    public List<IntArray> query(ArraySpecification specification){
        List<IntArray> result = new ArrayList<>();
        for (IntArray array : arrays) {
            if (specification.isSatisfiedBy(array)) {
                result.add(array);
            }
        }
        return result;
    }

    @Override
    public List<IntArray> sort(Comparator<IntArray> comparator){
        List<IntArray> result = new ArrayList<>(arrays);
        result.sort(comparator);
        return result;
    }
}
