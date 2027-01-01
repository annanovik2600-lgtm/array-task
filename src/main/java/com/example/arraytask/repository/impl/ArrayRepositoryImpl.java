package com.example.arraytask.repository.impl;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.repository.ArrayRepository;
import com.example.arraytask.specification.ArraySpecification;
import com.example.arraytask.specification.impl.IdSpecification;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ArrayRepositoryImpl implements ArrayRepository {
    private final List<IntArray> arrays = new ArrayList<>();

    @Override
    public boolean add(IntArray array){
        if (array == null){
            return false;
        }
        IdSpecification sameId = new IdSpecification(array.getId());
        List<IntArray> found = query(sameId);
        if(!found.isEmpty()){
            return false;
        }
        return arrays.add(array);
    }

    @Override
    public boolean  removeById(long id){
        for(int i = 0; i < arrays.size(); i++){
            IntArray array = arrays.get(i);
            if (array.getId() == id){
                arrays.remove(i);
                return true;
            }
        }
        return false;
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
    public List<IntArray> queryByStream(ArraySpecification specification) {
        return arrays.stream()
                .filter(array -> specification.isSatisfiedBy(array))
                .toList();
    }

    @Override
    public List<IntArray> sort(Comparator<IntArray> comparator){
        List<IntArray> result = new ArrayList<>(arrays);
        result.sort(comparator);
        return result;
    }
}
