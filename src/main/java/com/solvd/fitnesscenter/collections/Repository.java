package com.solvd.fitnesscenter.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Repository<T> implements Iterable<T> {
    private List<T> items;

    public Repository() {
        items = new ArrayList<>();
    }

    public void add(T item) {
        items.add(item);
    }

    public T get(int index) {
        return items.get(index);
    }

    public List<T> getAll() {
        return items;
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void printAll() {
        for (T item : items) {
            System.out.println(item);
        }
    }

    @Override
    public Iterator<T> iterator() {
        return items.iterator();
    }
}
