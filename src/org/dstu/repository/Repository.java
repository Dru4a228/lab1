package org.dstu.repository;

import java.util.List;
import java.util.function.Predicate;

public interface Repository<T> {
    void add(T item);
    void remove(T item);
    List<T> getAll();
    List<T> findByCondition(Predicate<T> condition);
}
