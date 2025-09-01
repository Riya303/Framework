package utils;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        try {
            properties.load(new FileInputStream("src/test/java/resources/config.properties"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    
    }
    public static String get(String key) {
        System.out.println(properties.getProperty(key));
        return properties.getProperty(key);
    }
}
