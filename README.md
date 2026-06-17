# Selenium Test Automation — Aura PMS

Automated UI tests for the **[Aura PMS](https://github.com/Ralph192/aura-pms)** web application, written in **Java** with **Selenium WebDriver** and **JUnit 5**. The tests run against the live, deployed app at `https://ralph192.github.io/aura-pms/`.

This project demonstrates an end-to-end automated testing workflow: launching a real browser, navigating a single-page application, interacting with forms and controls, and asserting on the resulting state.

## What This Tests

The suite is organized into focused test classes, mirroring how a QA engineer groups checks by concern:

### `SmokeTest` — basic health checks
The first line of defense. If these fail, the app is fundamentally broken.
- Page loads with the correct title (`Aura PMS`)
- Brand name is visible in the top bar
- All nine sidebar navigation buttons are present

### `NavigationTest` — single-page-app routing
Confirms that clicking the sidebar switches the main view correctly.
- Navigating to the Availability grid renders content
- Navigating to Housekeeping shows that view
- Navigating to Search reveals the guest-search input
- The user can return to the Dashboard after leaving it

### `SearchTest` — guest search feature
Exercises text input and dynamic results.
- The search input accepts typed text
- Searching renders a results container
- Clearing the search empties the input

### `DarkModeTest` — theme toggle
Verifies a stateful UI control behaves correctly.
- The dark-mode toggle button is present
- Clicking it changes the theme state (the `data-dark` attribute on `<html>`)
- Toggling twice returns to the original theme

## Tech Stack

- **Java 17**
- **Selenium WebDriver 4** — browser automation (uses built-in Selenium Manager, so no manual driver download is needed)
- **JUnit 5 (Jupiter)** — test framework and assertions
- **Maven** — build and dependency management
- **Chrome** — the browser under test (runs headless by default)

## Test Design Notes

- **Page Object–style helpers:** common actions (navigate to a view, run a search) are factored into helper methods to keep tests readable and reduce duplication.
- **Explicit waits:** dynamic content is awaited with `WebDriverWait` and `ExpectedConditions` rather than fixed sleeps, so tests are both reliable and fast.
- **Clean isolation:** a fresh browser is launched before each test and quit afterward (`@BeforeEach` / `@AfterEach`), so tests never affect one another.
- **Headless by default:** tests run without a visible window so they work on a CI server. Remove the `--headless=new` argument in `BaseTest` to watch them run.

## Running the Tests

You need **JDK 17+** and **Maven** installed.

```bash
# Run the whole suite
mvn test

# Run a single test class
mvn test -Dtest=SmokeTest

# Run a single test method
mvn test -Dtest=NavigationTest#navigateToSearch
```

Maven downloads Selenium and JUnit automatically on the first run. Selenium Manager then fetches the matching ChromeDriver, so there is no manual driver setup.

## Project Structure

```
selenium-aura-pms/
├── pom.xml
└── src/test/java/com/ralph/auratests/
    ├── BaseTest.java        # WebDriver setup/teardown shared by all tests
    ├── SmokeTest.java       # page load & core navigation present
    ├── NavigationTest.java  # view switching
    ├── SearchTest.java      # guest search feature
    └── DarkModeTest.java    # theme toggle
```

---

*Personal project demonstrating UI test automation skills for QA roles.*
