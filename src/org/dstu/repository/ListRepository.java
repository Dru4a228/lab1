package org.dstu.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ListRepository<T> implements Repository<T> {
    private List<T> items = new ArrayList<T>();

    @Override
    public void add(T item) {
        items.add(item);
    }

    @Override
    public void remove(T item) {
        items.remove(item);
    }

    @Override
    public List<T> getAll() {
        return items;
    }

    @Override
    public List<T> findByCondition(Predicate<T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
}
