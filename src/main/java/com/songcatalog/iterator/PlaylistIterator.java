package com.songcatalog.iterator;

import com.songcatalog.domain.MusicComponent;
import java.util.Iterator;
import java.util.List;

public class PlaylistIterator implements Iterator<MusicComponent> {

    private final List<MusicComponent> components;
    private int index = 0;

    public PlaylistIterator(List<MusicComponent> components) {
        this.components = components;
    }

    @Override
    public boolean hasNext() { return index < components.size(); }

    @Override
    public MusicComponent next() { return components.get(index++); }
}
