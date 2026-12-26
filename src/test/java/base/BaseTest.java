package base;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ReadConfig;

@Listeners(utilities.TestListener.class)
public class BaseTest {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public ReadConfig config = new ReadConfig();
    public Logger logger = LogManager.getLogger(this.getClass());

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setup(Method method) {
        String browser = config.getBrowser();
        WebDriver localDriver;

        if (browser.equalsIgnoreCase("chrome")) {
            if (isGrid()) {
                localDriver = createRemoteDriver(chromeOptions());
            } else {
                WebDriverManager.chromedriver().setup();
                localDriver = new ChromeDriver(chromeOptions());
            }
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            localDriver = new FirefoxDriver(firefoxOptions());
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            localDriver = new EdgeDriver(edgeOptions());
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.set(localDriver);
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        getDriver().get(config.getUiUrl());
        logger.info("Browser launched: " + browser + " | Headless: " + isHeadless());
        logger.info("Opened URL: " + config.getUiUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
            logger.info("Browser closed");
        }
    }

    // Command line (-Dheadless=true) wins over config file value
    private boolean isHeadless() {
        return Boolean.parseBoolean(
                System.getProperty("headless", ReadConfig.getProperty("headless")));
    }
    
    // Command line (-Dexecution=grid) wins over config file value
    private boolean isGrid() {
        return "grid".equalsIgnoreCase(
                System.getProperty("execution", ReadConfig.getProperty("execution")));
    }

    private WebDriver createRemoteDriver(Capabilities options) {
        try {
            return new RemoteWebDriver(URI.create(ReadConfig.getProperty("grid_url")).toURL(), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid grid_url in config", e);
        }
    }

    private ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (isHeadless()) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return options;
    }

    private FirefoxOptions firefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (isHeadless()) {
            options.addArguments("-headless", "--width=1920", "--height=1080");
        }
        return options;
    }

    private EdgeOptions edgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (isHeadless()) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return options;
    }
}