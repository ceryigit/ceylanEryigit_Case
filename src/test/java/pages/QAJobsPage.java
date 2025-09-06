package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utils.WaitUtils;

import java.util.List;

public class QAJobsPage {
    private final WebDriver driver;
    private final By seeAllQAButton = By.xpath("//*[contains(@class,'btn') and contains(text(),'See all QA jobs')]");
    private final By locationDropdown = By.xpath("//*[@aria-labelledby='select2-filter-by-location-container']//*[@class='select2-selection__arrow']");
    private final By departmentDropDown = By.xpath("//*[@aria-labelledby='select2-filter-by-department-container']//*[@class='select2-selection__arrow']");
    private final By dropDownOptions = By.xpath("//*[@class='select2-results__option']");
    private final By positionCards = By.xpath("//*[contains(@class,'position-list-item-wrapper')]");
    private final By viewRoleButton = By.xpath(".//a[contains(@class,'btn') and contains(@class,'btn-navy')]");

    public QAJobsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToQAJobsPage() {
        driver.get("https://useinsider.com/careers/quality-assurance/");
        WaitUtils.waitForElementClickable(driver, seeAllQAButton, 10).click();
        WaitUtils.waitForUrlContains(driver, "https://useinsider.com/careers/open-positions/?department=qualityassurance", 10);
    }

    public void selectLocation(String locationName) throws InterruptedException {
        WaitUtils.waitForElementClickable(driver, locationDropdown, 10).click();
        List<WebElement> locations;
        while (true) {
            Thread.sleep(3000);
            locations = driver.findElements(dropDownOptions);
            if (locations.size() > 1) break;
            WaitUtils.waitForElementClickable(driver, locationDropdown, 2).click();
        }

        for (WebElement location : locations) {
            if (location.getText().trim().equals(locationName)) {
                location.click();
                break;
            }
        }
        WaitUtils.waitForPresenceOfAll(driver, positionCards, 10);
    }
    public void selectDepartment(String departmentName) throws InterruptedException {
        WaitUtils.waitForElementClickable(driver, departmentDropDown, 10).click();
        List<WebElement> departments;
        while (true) {
            Thread.sleep(3000);
            departments = driver.findElements(dropDownOptions);
            if (departments.size() > 1) break;
            WaitUtils.waitForElementClickable(driver, departmentDropDown, 2).click();
        }

        for (WebElement qaDepartment : departments) {
            if (qaDepartment.getText().trim().equals(departmentName)) {
                qaDepartment.click();
                break;
            }
        }
        WaitUtils.waitForPresenceOfAll(driver, positionCards, 10);
    }

    public List<WebElement> getPositionCards() {
        return driver.findElements(positionCards);
    }

    public void openFirstPositionAndClickViewRole() {
        List<WebElement> cards = getPositionCards();
        if (cards.isEmpty()) throw new RuntimeException("No position cards found");
        Actions actions = new Actions(driver);
        WebElement first = cards.get(0);
        actions.moveToElement(first).perform();
        WebElement viewBtn = first.findElement(viewRoleButton);
        actions.moveToElement(viewBtn).click().perform();
    }
}
