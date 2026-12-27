package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    static {
        try {
            String path = "src/test/resources/config.properties";
            FileInputStream input = new FileInputStream(path);
            properties = new Properties();
            properties.load(input);
            input.close();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Configuration file not found at src/test/resources/config.properties");
        }
    }

    public static String getProperty(String key) {
        // A value given on the command line (-Dkey=value) wins over the file.
        return System.getProperty(key, properties.getProperty(key));
    }

    /** The address of the site under test, always ending with a slash. */
    public static String getBaseUrl() {
        return "live".equalsIgnoreCase(getProperty("site")) ? getProperty("url") : DemoSite.url() + "/";
    }
}