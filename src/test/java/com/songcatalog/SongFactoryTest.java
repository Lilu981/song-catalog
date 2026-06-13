package com.songcatalog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Song;
import com.songcatalog.exception.InvalidSongException;
import com.songcatalog.factory.DefaultSongFactory;

class SongFactoryTest {

    private final DefaultSongFactory factory = new DefaultSongFactory();

    @Test
    void createValidSong() {//verifica creazione valida
        Song song = factory.create("Yesterday", "Beatles", Genre.POP, 1965, 125);
        assertEquals("Yesterday", song.getName());
        assertEquals("Beatles", song.getArtist());
        assertEquals(Genre.POP, song.getGenre());
    }

    @Test
    void emptyTitleThrows() {//verifica input vuoti
        assertThrows(InvalidSongException.class, () -> factory.create("", "Beatles"));
    }

    @Test
    void emptyArtistThrows() {
        assertThrows(InvalidSongException.class, () -> factory.create("Yesterday", ""));
    }
}
