package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.QAJobsPage;
import utils.WaitUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class QAJobsTest extends BaseTest {

    @Test
    public void verifyQAJobsFiltering() throws InterruptedException {
        QAJobsPage job = new QAJobsPage(driver);
        job.goToQAJobsPage();
        job.selectLocation("Istanbul, Turkiye");
        job.selectDepartment("Quality Assurance");

        List<WebElement> cards = job.getPositionCards();
        assertTrue(cards.size() > 0, "No QA jobs found for Istanbul");

        for (WebElement card : cards) {
            String location = card.findElement(By.xpath(".//*[contains(@class,'position-location')]")).getText().trim();
            String department = card.findElement(By.xpath(".//*[contains(@class,'position-department text')]")).getText().trim();
            assertEquals("Istanbul, Turkiye", location);
            assertEquals("Quality Assurance", department);
        }
        String originalWindow = driver.getWindowHandle();
        QAJobsPage qa = new QAJobsPage(driver);
        qa.openFirstPositionAndClickViewRole();
        WaitUtils.waitForNumberOfWindows(driver, 2, 10);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        String newUrl = driver.getCurrentUrl();
        assertTrue(newUrl.contains("jobs.lever.co/useinsider"), "Unexpected opened URL: " + newUrl);
        driver.close();
        driver.switchTo().window(originalWindow);
    }
}
