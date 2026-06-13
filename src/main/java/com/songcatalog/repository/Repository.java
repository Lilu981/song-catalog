package com.songcatalog.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {

    //Generics - feature di linguaggio parametizzare i tipi (T = qualsiasi tipo)
    void add(T item);

    void remove(T item);

    List<T> findAll();

    Optional<T> findByName(String name);
}
