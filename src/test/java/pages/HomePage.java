package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class HomePage {
    private final WebDriver driver;
    private final By acceptBtn = By.id("wt-cli-accept-all-btn");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void acceptCookiesIfVisible() {
        try {
            WaitUtils.waitForElementClickable(driver, acceptBtn, 2).click();
        } catch (Exception ignored) {
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
