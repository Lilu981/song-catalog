package com.songcatalog.domain;

import java.util.ArrayList;
import java.util.List;

import com.songcatalog.iterator.PlaylistIterator;

public class Playlist implements MusicComponent, Iterable<MusicComponent> {

    private final String name;
    private final List<MusicComponent> components = new ArrayList<>();//lista dinamica - nodo composito

    public Playlist(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    public void add(MusicComponent component) {
        components.add(component);
    }

    public void remove(MusicComponent component) {
        components.remove(component);
    }

    public List<MusicComponent> getComponents() {
        return components;
    }

    // metodo display() con il ciclo ricorsivo - composite pattern strutturale 
    @Override
    public void display(String indent) {
        System.out.println(indent + "[Playlist] " + name);
        for (MusicComponent c : components) {
            c.display(indent + "  ");
        }
    }

    @Override
    public PlaylistIterator iterator() {
        return new PlaylistIterator(components);
    }
}
