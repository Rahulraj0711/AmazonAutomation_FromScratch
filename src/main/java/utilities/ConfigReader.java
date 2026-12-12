package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static ConfigReader readerInstance;
    private final Properties properties;

    private ConfigReader() {
        properties=new Properties();
        try(InputStream input=getClass().getClassLoader().getResourceAsStream("config.properties")) {
            // FileInputStream fis=new FileInputStream("src/main/resources/config.properties");
            if(input==null) {
                throw new RuntimeException("Unable to find config.properties file.");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static ConfigReader getInstance() {
        if(readerInstance==null) {
            readerInstance=new ConfigReader();
        }
        return readerInstance;
    }

    public String getBaseUrl() {
        return properties.getProperty("baseURL");
    }

    public String getBrowser() {
        return properties.getProperty("browser");
    }

    public int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicitWait"));
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless"));
    }
}
