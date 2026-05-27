package com.songcatalog.factory;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Song;

public interface SongFactory {
    Song create(String title, String artist);
    Song create(String title, String artist, Genre genre, int year, int duration);
}
