package com.songcatalog.domain;
//--------------------------------
//Composite pattern strutturale - foglia e nodo con interfaccia comune  (trattare allo stesso modo oggetto singolo e contenitore)
//--------------------------------

public interface MusicComponent {

    String getName();

    void display(String indent);
}
//Astrazione - esporre solo il necessario, nascondere i dettagli - interfaccia
