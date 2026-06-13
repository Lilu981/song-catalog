package com.songcatalog.app;

import java.util.Scanner;

import com.songcatalog.domain.Genre;
import com.songcatalog.domain.Playlist;
import com.songcatalog.domain.Song;
import com.songcatalog.exception.CatalogException;
import com.songcatalog.factory.DefaultSongFactory;
import com.songcatalog.io.CatalogIO;
import com.songcatalog.repository.SongRepository;

public class CatalogApp {

    private static final String FILE_PATH = "catalog.txt";//no hardcoded secrets (no password no chiavi API)

    private final SongRepository repo = new SongRepository();
    private final DefaultSongFactory factory = new DefaultSongFactory();
    private final CatalogIO io = new CatalogIO();
    private final AppLogger logger = AppLogger.getInstance();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new CatalogApp().run();
    }

    private void run() {
        try (scanner) {
            System.out.println("Song Catalog");
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1" ->
                        aggiungiCanzone();
                    case "2" ->
                        visualizzaTutte();
                    case "3" ->
                        cercaPerGenere();
                    case "4" ->
                        creaPlaylist();
                    case "5" ->
                        salva();
                    case "6" ->
                        carica();
                    case "0" ->
                        running = false;
                    default ->
                        System.out.println("Scelta non valida.");
                }
            }
            System.out.println("Arrivederci!");
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Aggiungi canzone");
        System.out.println("2. Visualizza tutte le canzoni");
        System.out.println("3. Cerca per genere");
        System.out.println("4. Crea playlist");
        System.out.println("5. Salva catalogo su file");
        System.out.println("6. Carica catalogo da file");
        System.out.println("0. Esci");
        System.out.print("Scelta: ");
    }

    private void aggiungiCanzone() {
        try {
            System.out.print("Titolo: ");
            String title = scanner.nextLine();
            System.out.print("Artista: ");
            String artist = scanner.nextLine();
            System.out.print("Genere (METAL/ROCK/JAZZ/CLASSICAL/BLUES/ELECTRONIC/POP): ");
            Genre genre = Genre.valueOf(scanner.nextLine().trim().toUpperCase());//rimuove spazi - normalizza il genere - input sanitization
            System.out.print("Anno: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Durata in secondi: ");
            int duration = Integer.parseInt(scanner.nextLine().trim());

            Song song = factory.create(title, artist, genre, year, duration);
            repo.add(song);
            logger.info("Aggiunta canzone: " + title);
            System.out.println("Canzone aggiunta.");
        } catch (IllegalArgumentException e) {
            System.out.println("Errore: genere o numero non valido.");
        } catch (CatalogException e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    private void visualizzaTutte() {
        if (repo.size() == 0) {
            System.out.println("Il catalogo e' vuoto.");
            return;
        }
        repo.findAll().forEach(s -> s.display(""));
    }

    private void cercaPerGenere() {
        System.out.print("Genere: ");
        try {
            Genre genre = Genre.valueOf(scanner.nextLine().trim().toUpperCase());
            var list = repo.findByGenre(genre);
            if (list.isEmpty()) {
                System.out.println("Nessuna canzone trovata.");
            } else {
                list.forEach(s -> s.display(""));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Genere non valido.");
        }
    }

    private void creaPlaylist() {
        System.out.print("Nome playlist: ");
        Playlist playlist = new Playlist(scanner.nextLine());
        System.out.println("Inserisci i titoli delle canzoni (invio vuoto per terminare):");
        while (true) {
            System.out.print("Titolo: ");
            String title = scanner.nextLine();
            if (title.isBlank()) {
                break;
            }
            try {
                playlist.add(repo.getOrThrow(title));
                System.out.println("Aggiunta.");
            } catch (CatalogException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println();
        playlist.display("");
    }

    private void salva() {
        if (repo.size() == 0) {
            System.out.println("Catalogo vuoto, salvataggio annullato.");
            return;
        }
        try {
            io.save(repo, FILE_PATH);
            logger.info("Catalogo salvato.");
            System.out.println("Salvato in " + FILE_PATH);
        } catch (CatalogException e) {
            System.out.println("Errore salvataggio: " + e.getMessage());
        }
    }

    private void carica() {
        try {
            io.load(repo, FILE_PATH);
            logger.info("Catalogo caricato.");
            System.out.println("Caricato da " + FILE_PATH);
        } catch (CatalogException e) {// controlled exceptioption propagationmostra solo messagio sicuro
            System.out.println("Errore caricamento: " + e.getMessage());
        }
    }
}
