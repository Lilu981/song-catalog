# Song Catalog

Progetto finale OOP — EPICODE Institute of Technology
Java 21 · Maven · JUnit 5

---

## Descrizione

Song Catalog è un'applicazione da terminale per gestire un catalogo di canzoni.
L'utente può aggiungere canzoni, visualizzarle, filtrarle per genere, creare playlist e salvare/caricare il catalogo su file di testo.

---

## Diagramma UML

![Class Diagram](song_catalog.png)

---

## Prerequisiti

- Java 21 (JDK)
- Maven 3.6+

---

## Build e avvio

Compilare il progetto:

    mvn compile

Avviare l'applicazione:

    mvn exec:java

Eseguire i test:

    mvn test

---

## Struttura del progetto

    song-catalog/
    ├── pom.xml
    ├── README.md
    ├── song_catalog.png
    ├── song_catalog.drawio
    └── src/
        ├── main/java/com/songcatalog/
        │   ├── app/
        │   │   ├── AppLogger.java          (Singleton + Logging)
        │   │   └── CatalogApp.java         (main — menu da terminale)
        │   ├── domain/
        │   │   ├── Genre.java              (enum dei generi musicali)
        │   │   ├── MusicComponent.java     (interface — Composite)
        │   │   ├── Song.java               (leaf — Builder)
        │   │   └── Playlist.java           (nodo composito)
        │   ├── factory/
        │   │   ├── SongFactory.java        (interface — Factory)
        │   │   └── DefaultSongFactory.java (implementazione)
        │   ├── iterator/
        │   │   └── PlaylistIterator.java   (Iterator pattern)
        │   ├── repository/
        │   │   ├── Repository.java         (interface generica — Generics)
        │   │   └── SongRepository.java     (Collections + Generics)
        │   ├── exception/
        │   │   ├── CatalogException.java   (eccezione base)
        │   │   ├── SongNotFoundException.java
        │   │   └── InvalidSongException.java
        │   └── io/
        │       └── CatalogIO.java          (Java I/O + Exception Shielding)
        └── test/java/com/songcatalog/
            ├── SongFactoryTest.java
            ├── SongRepositoryTest.java
            └── ExceptionTest.java

---

## Pattern implementati

| Pattern             | Dove                                                           |
| ------------------- | -------------------------------------------------------------- |
| Factory             | SongFactory, DefaultSongFactory                                |
| Composite           | MusicComponent (interface), Song (leaf), Playlist (nodo)       |
| Iterator            | PlaylistIterator, Playlist implementa Iterable                 |
| Exception Shielding | CatalogIO cattura IOException e lancia CatalogException        |
| Collections         | List<Song>, Map<Genre, List<Song>> in SongRepository           |
| Generics            | Repository<T>, SongRepository                                  |
| Java I/O            | CatalogIO salva e carica catalog.txt con BufferedReader/Writer |
| Logging             | AppLogger con java.util.logging                                |
| JUnit               | 3 classi di test, 9 test totali                                |
| Singleton           | AppLogger.getInstance()                                        |
| Builder             | Song.Builder (inner class)                                     |

---

## Formato file catalog.txt

Ogni riga rappresenta una canzone nel formato:

    titolo|artista|genere|anno|durataInSecondi

Esempio:

    The Trooper|Iron Maiden|METAL|1983|252
    Comfortably Numb|Pink Floyd|ROCK|1979|382

---

## Note

- Il file catalog.txt viene creato nella directory di esecuzione al primo salvataggio.
- Il logger scrive su console tramite java.util.logging.
- AppLogger è un Singleton: esiste una sola istanza per tutta l'applicazione.
- Song si costruisce tramite il pattern Builder: new Song.Builder("titolo", "artista").genre(...).year(...).build()
