package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {

    private static Properties pro;

    static {
        String env = System.getProperty("env", "qa");
        String path = "src/test/resources/config-" + env + ".properties";
        try {
            FileInputStream fis = new FileInputStream(path);
            pro = new Properties();
            pro.load(fis);
            System.out.println("Environment: " + env + " | Config file: " + path);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config, env=" + env + ", file=" + path + " : " + e.getMessage());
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
    public boolean isHeadless() {
        return Boolean.parseBoolean(pro.getProperty("headless", "false"));
    }

    public int getImplicitWait() {
        return Integer.parseInt(pro.getProperty("implicit_wait", "10"));
    }
}
