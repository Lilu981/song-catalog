package com.songcatalog.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Song;
import com.songcatalog.exception.CatalogException;
import com.songcatalog.repository.SongRepository;

public class CatalogIO {

    private static final String SEP = "\\|";

    public void save(SongRepository repo, String filePath) {
        //Java I/O classi Java per scrivere file con try-with-resources
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Song song : repo.findAll()) {
                writer.write(song.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            // Exception Shielding pattern Sicurezza converte IOException nasconde stack trace all'utente
            throw new CatalogException("Errore salvataggio: " + e.getMessage(), e);
        }
    }

    public void load(SongRepository repo, String filePath) {
        repo.clear(); //Java I/O classi Java per leggere file try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(SEP);
                if (p.length == 5) {
                    Song song = new Song.Builder(p[0], p[1])
                            .genre(Genre.valueOf(p[2]))
                            .year(Integer.parseInt(p[3]))
                            .duration(Integer.parseInt(p[4]))
                            .build();
                    repo.add(song);
                }
            }
        } catch (IOException e) {
            throw new CatalogException("Errore caricamento: " + e.getMessage(), e);
        }
    }
}
