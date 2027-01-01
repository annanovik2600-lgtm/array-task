package com.example.arraytask.repository;
import com.example.arraytask.entity.IntArray;
import com.example.arraytask.specification.ArraySpecification;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public interface ArrayRepository {
    boolean add(IntArray array);

    boolean removeById(long id);

    List<IntArray> query(ArraySpecification specification);

    List<IntArray> queryByStream(ArraySpecification specification);

    List<IntArray> sort(Comparator<IntArray> comparator);

}
