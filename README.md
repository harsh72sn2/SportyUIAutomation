# Twitch Web App Testing - AQA Home Test

This repository contains the first assignment from `IN_Home_Test-AQA.pdf`: a Selenium-based UI automation framework for validating the Twitch mobile web search and streamer page flow.

## Local Test Run

Add the local execution GIF here before submission:

![Twitch mobile web test running locally](docs/twitch-mobile-test-run.gif)

## Test Scenario

| Step | Assignment requirement | Project implementation |
| --- | --- | --- |
| 1 | Go to Twitch | Opens `https://www.twitch.tv/` from `BaseSetup` |
| 2 | Click the search icon | Clicks the Twitch `Browse` entry point |
| 3 | Input `StarCraft II` | Enters `StarCraft II` in the search field |
| 4 | Scroll down 2 times | Calls `scrollDownTimes(2)` |
| 5 | Select one streamer | Clicks a streamer channel from the results |
| 6 | Wait until streamer page loads and take a screenshot | Verifies the player settings button and attaches a screenshot to the Extent report |

## Tech Stack

- Java 11
- Selenium 4
- TestNG
- ChromeDriver with Chrome mobile emulation
- Extent Reports
- Maven

## Project Structure

| Path | Purpose |
| --- | --- |
| `src/test/java/tests/TwitchHomePageTest.java` | Main Twitch assignment test |
| `src/test/java/pages/HomePage.java` | Twitch page object and page actions |
| `src/main/java/Utils/BaseSetup.java` | Browser setup, mobile emulation, and test lifecycle |
| `src/main/java/Utils/ActionDriver.java` | Reusable Selenium actions |
| `src/main/java/Listeners/TestListener.java` | Extent report logging and screenshot capture |
| `TestReport/Report.html` | Generated test execution report |

## How to Run

Prerequisites:

- Java 11 or later
- Maven
- Google Chrome installed
- Compatible ChromeDriver available on the system path or managed by the local Selenium setup

Run the default mobile-emulation test:

```bash
mvn clean test
```


The framework defaults to the `mobile` browser profile, which configures Chrome mobile emulation with the `Nexus 5` device profile.

## Reporting

After execution, open:

```text
TestReport/Report.html
```

The report includes pass/fail status, execution logs, and a screenshot attached after successful test completion.

## Notes

- The assignment expects Chrome mobile emulation, which is configured in `BaseSetup`.
- Twitch may show different streamer results or pop-ups depending on location, login state, cookies, and live content availability.
- If Twitch displays a modal before video playback, the framework should handle it before asserting the streamer page is loaded.
