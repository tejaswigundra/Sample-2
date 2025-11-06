package griddemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.*;

import java.net.URL;

public class Griddemo {
    WebDriver driver;

    @Parameters("browser")
    @BeforeClass
    public void setup(@Optional("chrome") String browser) throws Exception {

        URL gridURL = new URL("http://localhost:4444/wd/hub");

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new", "--window-size=1920,1080");
            driver = new RemoteWebDriver(gridURL, options);

        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("-headless");
            driver = new RemoteWebDriver(gridURL, options);

        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }
    }

    @Test
    public void openPracticeSite() {
        driver.get("https://practice.tecskool.com/");
        System.out.println("✅ Page Title: " + driver.getTitle());
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
