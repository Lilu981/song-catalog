package com.songcatalog.app;

import java.util.logging.Logger;

public class AppLogger {

    private static AppLogger instance;
    private final Logger logger = Logger.getLogger("SongCatalog");

    private AppLogger() {
    }

    public static AppLogger getInstance() {
        if (instance == null) {
            instance = new AppLogger();
        }
        return instance;
    }

    public void info(String msg) {
        logger.info(msg);
    }

    public void warning(String msg) {
        logger.warning(msg);
    }
}
