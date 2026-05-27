package com.songcatalog.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {
    void add(T item);
    void remove(T item);
    List<T> findAll();
    Optional<T> findByName(String name);
}
