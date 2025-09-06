package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageTitleAndCookie() {
        HomePage home = new HomePage(driver);
        String expectedTitle = "#1 Leader in Individualized, Cross-Channel CX — Insider";
        assertEquals(expectedTitle, home.getTitle());
    }
}
