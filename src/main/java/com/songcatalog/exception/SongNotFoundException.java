package com.songcatalog.exception;
//Ereditarietà - da CatalogException

public class SongNotFoundException extends CatalogException {

    public SongNotFoundException(String name) {
        super("Canzone non trovata: " + name);
    }
}
