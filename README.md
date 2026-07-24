# Selenium 101 Certification — TestMu AI

Java + Selenium 4 + TestNG automation suite for the three required test
scenarios, run in parallel on the TestMu AI (LambdaTest) cloud Selenium Grid.

## What's automated

| Scenario | Class | Covers |
|---|---|---|
| 1 | `SimpleFormDemoTest` | Simple Form Demo — URL validation + message round-trip |
| 2 | `DragDropSliderTest` | Drag & Drop Sliders — drag "Default value 15" to 95 |
| 3 | `InputFormSubmitTest` | Input Form Submit — required-field validation + full submit + success message |

Each test uses at least 3 different locator strategies (`id`, `name`,
`linkText`, `xpath`, `cssSelector`) as required.

`testng.xml` runs all three classes in **parallel** on two browser/OS
combinations:
- Windows 10 + Chrome (latest)
- macOS Catalina + Safari (latest)

Change these in `testng.xml` if you want different combinations.

## Prerequisites

- Java 17+
- Maven 3.6+
- A TestMu AI account (sign up with the same email used for certification
  registration — gives you 100 free automation minutes)

## Setup

1. Get your **Username** and **Access Key** from your TestMu AI Profile page.
2. Export them as environment variables (never commit these to Git):

   ```bash
   export LT_USERNAME="your-testmu-username"
   export LT_ACCESS_KEY="your-testmu-access-key"
   ```

3. Install dependencies:

   ```bash
   mvn clean install -DskipTests
   ```

## Run the suite

```bash
mvn test
```

This runs `testng.xml`, which fires both browser/OS combinations in
parallel. Network logs, console logs, video recording, and screenshots
are enabled for every session via `LT:Options` in `BaseTest.java`, per the
assignment's "Important Notes".

## After running

1. Go to your TestMu AI **Automation Dashboard** and grab the **Test
   Session IDs** for both runs.
2. Push this repo to GitHub.
3. Share the repo privately with `admin@testmuaicertifications.com`.
4. Submit the GitHub repo URL + Test Session IDs on the exam portal within
   36 hours of the deadline.

## Project structure

```
selenium101/
├── pom.xml
├── testng.xml
├── README.md
└── src/test/java/tests/
    ├── BaseTest.java            # RemoteWebDriver setup/teardown against TestMu AI grid
    ├── SimpleFormDemoTest.java  # Scenario 1
    ├── DragDropSliderTest.java  # Scenario 2
    └── InputFormSubmitTest.java # Scenario 3
```

## Notes on locators

Locators were verified against the public LambdaTest/TestMu AI Selenium
Playground markup (`#seleniumform`, `#name`, `[name='email']`,
`#company`, `#websitename`, `select[name='country']`, `#inputCity`,
`[placeholder='Address 1']`, `[placeholder='Address 2']`, `#inputState`,
`#inputZip`). If TestMu AI updates the page markup, re-check these ids in
your browser's DevTools before re-running.
