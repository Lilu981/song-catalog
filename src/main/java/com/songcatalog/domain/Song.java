package com.songcatalog.domain;

public class Song implements MusicComponent {
//pattern composite strutturale interfaccia in comune a Playlist.java con MusicComponent.java
//Incapsulamento - tutti gli attributi sono private e final nessuno può modificarli dopo la creazione - si crea tramite Builder

    private final String title;
    private final String artist;
    private final Genre genre;
    private final int year;
    private final int durationSeconds;

    private Song(Builder builder) {
        this.title = builder.title;
        this.artist = builder.artist;
        this.genre = builder.genre;
        this.year = builder.year;
        this.durationSeconds = builder.durationSeconds;
    }

    @Override
    public String getName() {
        return title;
    }

    //riscrive metodo in interfaccia, stesso metodo comportamento diverso (Polimorfismo)
    @Override
    public void display(String indent) {
        System.out.println(indent + title + " - " + artist + " [" + genre + ", " + year + "]");
    }

    public String getArtist() {
        return artist;
    }

    public Genre getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public String toString() {
        return title + "|" + artist + "|" + genre + "|" + year + "|" + durationSeconds;
    }

    // -----------------------------------------------------------------------------------------------------------------------
    // Builder pattern - creazionale 5 costruttori multipli ( telescoping constructor) - costruzione fluente passo per passo
    // -----------------------------------------------------------------------------------------------------------------------
    public static class Builder {

        private final String title;
        private final String artist;
        private Genre genre = Genre.POP;
        private int year = 2000;
        private int durationSeconds = 0;

        public Builder(String title, String artist) {
            this.title = title;
            this.artist = artist;
        }

        public Builder genre(Genre genre) {
            this.genre = genre;
            return this;
        }

        public Builder year(int year) {
            this.year = year;
            return this;
        }

        public Builder duration(int seconds) {
            this.durationSeconds = seconds;
            return this;
        }

        public Song build() {
            return new Song(this);
        }
    }
}
