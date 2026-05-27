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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Song song : repo.findAll()) {
                writer.write(song.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            // Exception Shielding: wraps low-level IOException in domain exception
            throw new CatalogException("Errore salvataggio: " + e.getMessage(), e);
        }
    }

    public void load(SongRepository repo, String filePath) {
        repo.clear(); // Clear existing data before loading new data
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
            // Exception Shielding: wraps low-level IOException in domain exception
            throw new CatalogException("Errore caricamento: " + e.getMessage(), e);
        }
    }
}
