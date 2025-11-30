package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    private static WebDriver driver;
    private static Properties config;

    public static void loadConfig() throws IOException {
        if (config == null) {
            config = new Properties();
            try (FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/config.properties")) {
                config.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }
    }

    public static Properties getConfig() throws IOException {
        loadConfig();
        return config;
    }

    public static void initDriver() throws IOException {
        loadConfig();
        String browser = config.getProperty("browser");
        String url = config.getProperty("url");

        if (browser == null || browser.isEmpty()) {
            throw new RuntimeException("Browser not specified in config.properties");
        }

        switch (browser.toLowerCase()) {
            case "chrome":
               // WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "edge":
                //WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
        driver.get(url);
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}