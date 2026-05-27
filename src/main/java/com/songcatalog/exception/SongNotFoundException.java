package com.songcatalog.exception;

public class SongNotFoundException extends CatalogException {
    public SongNotFoundException(String name) {
        super("Canzone non trovata: " + name);
    }
}
