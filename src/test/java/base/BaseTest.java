package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import pages.HomePage;

public class BaseTest {
    protected static WebDriver driver;

    @BeforeEach
    public void setUp() {
        Path driverPath = Paths.get("src", "test", "resources", "drivers", System.getProperty("os.name").toLowerCase().contains("win") ? "chromedriver.exe" : "chromedriver");
        System.setProperty("webdriver.chrome.driver", driverPath.toAbsolutePath().toString());

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://useinsider.com/");
        HomePage cookie = new HomePage(driver);
        cookie.acceptCookiesIfVisible();
    }

    @AfterEach
    public void quitChrome() {
            driver.quit();
    }
}
