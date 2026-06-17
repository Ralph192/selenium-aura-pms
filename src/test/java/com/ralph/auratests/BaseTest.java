package com.ralph.auratests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Base class for all Aura PMS UI tests.
 *
 * Handles the common setup and teardown so every test starts with a fresh
 * browser pointed at the live application and closes it cleanly afterward.
 *
 * Selenium 4.6+ includes Selenium Manager, which downloads the correct
 * ChromeDriver automatically — no manual driver setup required.
 */
public abstract class BaseTest {

    /** The live, deployed Aura PMS application under test. */
    protected static final String BASE_URL = "https://ralph192.github.io/aura-pms/";

    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Run headless so tests work on a CI server with no screen.
        // Comment out the next line to watch the browser run locally.
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1400,900");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");

        driver = new ChromeDriver(options);

        // Implicit wait: give elements up to 10s to appear before failing.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(BASE_URL);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
