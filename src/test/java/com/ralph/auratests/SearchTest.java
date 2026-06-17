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
 * Search tests: exercise the guest-search feature. These demonstrate typing
 * into an input, triggering a search, and asserting on the rendered results.
 */
@DisplayName("Aura PMS - Search Tests")
public class SearchTest extends BaseTest {

    private void goToSearch() {
        driver.findElement(By.id("nav5")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("gsearch")));
    }

    @Test
    @DisplayName("Search input accepts text")
    void searchInputAcceptsText() {
        goToSearch();
        WebElement searchBox = driver.findElement(By.id("gsearch"));
        searchBox.sendKeys("Smith");
        assertEquals("Smith", searchBox.getAttribute("value"),
                "The search box should contain the typed text");
    }

    @Test
    @DisplayName("Searching renders a results container")
    void searchRendersResults() {
        goToSearch();
        WebElement searchBox = driver.findElement(By.id("gsearch"));
        searchBox.sendKeys("a"); // broad query likely to match sample data

        // The results render into a container with id="gsearch-results"
        WebElement results = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("gsearch-results")));

        assertTrue(results.isDisplayed(),
                "A results container should be shown after searching");
    }

    @Test
    @DisplayName("Clearing the search empties the input")
    void clearingSearchEmptiesInput() {
        goToSearch();
        WebElement searchBox = driver.findElement(By.id("gsearch"));
        searchBox.sendKeys("temporary");
        searchBox.clear();
        assertEquals("", searchBox.getAttribute("value"),
                "The search box should be empty after clearing");
    }
}
