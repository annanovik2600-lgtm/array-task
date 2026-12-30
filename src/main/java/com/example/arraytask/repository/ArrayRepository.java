package com.example.arraytask.repository;
import com.example.arraytask.entity.IntArray;
import com.example.arraytask.specification.ArraySpecification;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public interface ArrayRepository {
    void add(IntArray array);

    void removeById(long id);

    Optional<IntArray> findById(long id);

    List<IntArray> findAll ();

    List<IntArray> query(ArraySpecification specification);

    List<IntArray> sort(Comparator<IntArray> comparator);

}
