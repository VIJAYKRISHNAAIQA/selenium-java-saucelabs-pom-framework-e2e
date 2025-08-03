package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class TestDataUtil {

    public static String getData(String key) {
        Properties prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("resources/testdata.properties");
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prop.getProperty(key);
    }
}
