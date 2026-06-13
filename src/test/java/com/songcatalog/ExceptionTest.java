package com.songcatalog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Song;
import com.songcatalog.exception.SongNotFoundException;
import com.songcatalog.repository.SongRepository;

class ExceptionTest {//verifica song not found e remove

    @Test
    void getOrThrowThrowsSongNotFoundException() {
        SongRepository repo = new SongRepository();
        assertThrows(SongNotFoundException.class, () -> repo.getOrThrow("NonEsiste"));
    }

    @Test
    void exceptionMessageContainsTitle() {
        SongNotFoundException ex = new SongNotFoundException("Bohemian Rhapsody");
        assertTrue(ex.getMessage().contains("Bohemian Rhapsody"));
    }

    @Test
    void removeReducesSize() {
        SongRepository repo = new SongRepository();
        Song song = new Song.Builder("Test", "Artist").genre(Genre.POP).year(2020).build();
        repo.add(song);
        repo.remove(song);
        assertEquals(0, repo.size());
    }
}
