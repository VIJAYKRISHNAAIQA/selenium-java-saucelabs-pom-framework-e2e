package utils;

import java.util.logging.*;

public class LogUtil {
    private static Logger logger;

    public static Logger getLogger(Class<?> clazz) {
        if (logger == null) {
            logger = Logger.getLogger(clazz.getName());
            logger.setLevel(Level.ALL);
            ConsoleHandler handler = new ConsoleHandler();
            handler.setLevel(Level.ALL);
            logger.addHandler(handler);
        }
        return logger;
    }
}
