package com.songcatalog.iterator;

import java.util.Iterator;
import java.util.List;

import com.songcatalog.domain.MusicComponent;

public class PlaylistIterator implements Iterator<MusicComponent> {

    private final List<MusicComponent> components;
    private int index = 0;

    public PlaylistIterator(List<MusicComponent> components) {
        this.components = components;
    }
//Iterator pattern comportamentale - scorre collezione senza esporre struttura interna (for-each)

    @Override
    public boolean hasNext() {
        return index < components.size();
    }

    @Override
    public MusicComponent next() {
        return components.get(index++);
    }
}
