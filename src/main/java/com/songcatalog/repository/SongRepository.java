package com.songcatalog.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Song;
import com.songcatalog.exception.SongNotFoundException;

public class SongRepository implements Repository<Song> {
//libreria Java per gestire gruppi di oggetti

    private final List<Song> songs = new ArrayList<>();// Collections - mantiene ordine inserimento
    private final Map<Genre, List<Song>> byGenre = new HashMap<>();//Collections - ricerca rapida per genere

    @Override
    public void add(Song song) {
        songs.add(song);
        byGenre.computeIfAbsent(song.getGenre(), k -> new ArrayList<>()).add(song);
    }

    @Override
    public void remove(Song song) {
        songs.remove(song);
        List<Song> list = byGenre.get(song.getGenre());
        if (list != null) {
            list.remove(song);
        }
    }

    @Override
    public List<Song> findAll() {
        return Collections.unmodifiableList(songs);
    }

    @Override
    public Optional<Song> findByName(String name) {
        return songs.stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<Song> findByGenre(Genre genre) {
        return byGenre.getOrDefault(genre, Collections.emptyList());
    }

    public Song getOrThrow(String name) {
        return findByName(name)
                .orElseThrow(() -> new SongNotFoundException(name));
    }

    public int size() {
        return songs.size();
    }

    public void clear() {
        songs.clear();
        byGenre.clear();
    }
}
