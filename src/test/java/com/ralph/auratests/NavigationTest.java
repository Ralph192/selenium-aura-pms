package com.ralph.auratests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Navigation tests: verify that clicking the sidebar buttons switches the
 * main view as expected. These confirm the single-page-app routing works.
 */
@DisplayName("Aura PMS - Navigation Tests")
public class NavigationTest extends BaseTest {

    /**
     * Helper that clicks a nav button and waits for the main content area
     * to update. Returns the main content element for assertions.
     */
    private WebElement clickNavAndGetMain(String navId) {
        driver.findElement(By.id(navId)).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mc")));
    }

    @Test
    @DisplayName("Clicking Availability shows the grid view")
    void navigateToAvailability() {
        WebElement main = clickNavAndGetMain("nav1");
        assertTrue(main.isDisplayed(), "Main content should be visible after navigating");
        assertFalse(main.getText().isBlank(),
                "The Availability view should render some content");
    }

    @Test
    @DisplayName("Clicking Housekeeping shows the housekeeping view")
    void navigateToHousekeeping() {
        WebElement main = clickNavAndGetMain("nav8");
        assertTrue(main.isDisplayed(), "Housekeeping view should be visible");
    }

    @Test
    @DisplayName("Clicking Search shows the reservation search view")
    void navigateToSearch() {
        clickNavAndGetMain("nav5");
        // The search view contains a guest-search input box (id="gsearch")
        WebElement searchBox = driver.findElement(By.id("gsearch"));
        assertTrue(searchBox.isDisplayed(),
                "The guest search input should appear in the Search view");
    }

    @Test
    @DisplayName("Can navigate back to the Dashboard")
    void navigateBackToDashboard() {
        // Go away from the dashboard...
        clickNavAndGetMain("nav8");
        // ...then back to it
        WebElement main = clickNavAndGetMain("nav0");
        assertTrue(main.isDisplayed(), "Dashboard should be reachable again");
    }
}
