package com.songcatalog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Song;
import com.songcatalog.repository.SongRepository;

class SongRepositoryTest {

    private SongRepository repo;//verifica operazioni di aggiunta, ricerca e filtraggio 

    @BeforeEach
    void setUp() {
        repo = new SongRepository();
        repo.add(new Song.Builder("Yesterday", "Beatles").genre(Genre.POP).year(1965).build());
        repo.add(new Song.Builder("Comfortably Numb", "Pink Floyd").genre(Genre.ROCK).year(1979).build());
    }

    @Test
    void findAllReturnsBothSongs() {
        assertEquals(2, repo.findAll().size());
    }

    @Test
    void findByGenreReturnsCorrect() {
        var rocks = repo.findByGenre(Genre.ROCK);
        assertEquals(1, rocks.size());
        assertEquals("Comfortably Numb", rocks.get(0).getName());
    }

    @Test
    void findByNameOptional() {
        assertTrue(repo.findByName("Yesterday").isPresent());
        assertFalse(repo.findByName("NonEsiste").isPresent());
    }
}
