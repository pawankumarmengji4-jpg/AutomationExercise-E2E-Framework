package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {

    private static Properties pro;

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            pro = new Properties();
            pro.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("config.properties load nahi hua: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        return pro.getProperty(key);
    }

    public String getBrowser() {
        return pro.getProperty("browser");
    }

    public String getUiUrl() {
        return pro.getProperty("ui_url");
    }

    public String getBaseUrl() {
        return pro.getProperty("base_url");
    }

    public String getApiUrl() {
        return pro.getProperty("api_base_url");
    }

    public String getApiBaseUrl() {
        return pro.getProperty("api_base_url");
    }
}