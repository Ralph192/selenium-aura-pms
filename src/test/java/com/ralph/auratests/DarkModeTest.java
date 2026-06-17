package com.ralph.auratests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Theme tests: verify the dark-mode toggle actually changes the page state.
 *
 * Aura PMS switches themes by setting a `data-dark="1"` attribute on the
 * root <html> element, so we assert on that attribute before and after
 * clicking the toggle button (id="dark-btn").
 */
@DisplayName("Aura PMS - Dark Mode Tests")
public class DarkModeTest extends BaseTest {

    private String rootDarkAttribute() {
        WebElement html = driver.findElement(By.tagName("html"));
        String value = html.getAttribute("data-dark");
        return value == null ? "" : value;
    }

    @Test
    @DisplayName("Dark mode toggle button is present")
    void darkToggleIsPresent() {
        WebElement toggle = driver.findElement(By.id("dark-btn"));
        assertTrue(toggle.isDisplayed(), "The dark mode toggle should be visible");
    }

    @Test
    @DisplayName("Clicking the toggle enables dark mode")
    void togglingEnablesDarkMode() {
        String before = rootDarkAttribute();
        driver.findElement(By.id("dark-btn")).click();
        String after = rootDarkAttribute();

        assertNotEquals(before, after,
                "The dark-mode attribute should change after clicking the toggle");
    }

    @Test
    @DisplayName("Toggling twice returns to the original theme")
    void togglingTwiceReturnsToOriginal() {
        String original = rootDarkAttribute();
        WebElement toggle = driver.findElement(By.id("dark-btn"));

        toggle.click();
        toggle.click();

        assertEquals(original, rootDarkAttribute(),
                "Toggling dark mode twice should return to the original theme");
    }
}
