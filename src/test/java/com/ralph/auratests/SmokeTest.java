package com.ralph.auratests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Smoke tests: the most basic checks that confirm the application loads and
 * its core navigation is present. If these fail, something is fundamentally
 * broken and the deeper tests are not worth running.
 */
@DisplayName("Aura PMS - Smoke Tests")
public class SmokeTest extends BaseTest {

    @Test
    @DisplayName("Page loads with the correct title")
    void pageLoadsWithCorrectTitle() {
        String title = driver.getTitle();
        assertEquals("Aura PMS", title,
                "The page title should be 'Aura PMS'");
    }

    @Test
    @DisplayName("Brand name is visible in the top bar")
    void brandIsVisible() {
        WebElement brand = driver.findElement(By.className("brand"));
        assertTrue(brand.isDisplayed(), "The brand element should be visible");
        assertTrue(brand.getText().contains("Aura"),
                "The brand should contain the text 'Aura'");
    }

    @Test
    @DisplayName("All main navigation buttons are present")
    void allNavigationButtonsPresent() {
        // The sidebar nav buttons in Aura PMS have ids nav0..nav5, nav8, nav9, navA
        String[] navIds = {"nav0", "nav1", "nav2", "nav3", "nav4", "nav5", "nav8", "nav9", "navA"};

        for (String id : navIds) {
            WebElement navButton = driver.findElement(By.id(id));
            assertTrue(navButton.isDisplayed(),
                    "Navigation button '" + id + "' should be visible");
        }
    }
}
