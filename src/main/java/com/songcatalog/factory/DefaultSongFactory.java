package com.songcatalog.factory;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Song;
import com.songcatalog.exception.InvalidSongException;

public class DefaultSongFactory implements SongFactory {

    @Override
    public Song create(String title, String artist) {
        validate(title, artist);
        return new Song.Builder(title, artist).build();
    }

    @Override
    public Song create(String title, String artist, Genre genre, int year, int duration) {
        validate(title, artist);
        return new Song.Builder(title, artist)
                .genre(genre)
                .year(year)
                .duration(duration)
                .build();
    }
//Factory pattern creazionale - centralizza la validazione - input sanitization

    private void validate(String title, String artist) {
        if (title == null || title.isBlank()) {
            throw new InvalidSongException("Titolo non valido");
        }
        if (artist == null || artist.isBlank()) {
            throw new InvalidSongException("Artista non valido");
        }
    }
}
