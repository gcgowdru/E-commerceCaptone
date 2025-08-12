package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    public static void initProp() {
        if (prop == null) {
            try {
                FileInputStream ip = new FileInputStream("src/test/resources/config/config.properties");
                prop = new Properties();
                prop.load(ip);
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to load config.properties");
            }
        }
    }

    public static String getProperty(String key) {
        if (prop == null) {
            throw new IllegalStateException("Config not initialized. Call initProp() first.");
        }
        return prop.getProperty(key);
    }
}
