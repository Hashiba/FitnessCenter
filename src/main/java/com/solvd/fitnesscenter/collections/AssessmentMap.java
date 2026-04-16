package com.solvd.fitnesscenter.collections;

import java.util.HashMap;
import java.util.Map;

public class AssessmentMap<K, V> {
    private Map<K, V> records;

    public AssessmentMap() {
        records = new HashMap<>();
    }

    public void put(K key, V value) {
        records.put(key, value);
    }

    public V get(K key) {
        return records.get(key);
    }

    public boolean containsKey(K key) {
        return records.containsKey(key);
    }

    public int size() {
        return records.size();
    }

    public void printEntries() {
        records.entrySet()
                .stream()
                .forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));
    }
}
