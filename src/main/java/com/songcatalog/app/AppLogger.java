package com.songcatalog.app;

import java.util.logging.Logger;

public class AppLogger {

    private static AppLogger instance;// static appartiene alla classe non all'oggetto è condivisa da tutti, unica
    private final Logger logger = Logger.getLogger("SongCatalog");

    private AppLogger() {
    }

    public static AppLogger getInstance() {//Singleton pattern creazionale - una sola istanza per evitare conflitti, costruttore private
        if (instance == null) {
            instance = new AppLogger();
        }
        return instance;
    }

//Logging - pratica di registrare eventi 
    public void info(String msg) {
        logger.info(msg);
    }

    public void warning(String msg) {
        logger.warning(msg);
    }
}
