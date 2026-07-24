package tests;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Base class for all Selenium 101 tests.
 * Spins up a RemoteWebDriver session on the TestMu AI (LambdaTest) Selenium Grid.
 *
 * Credentials are read from environment variables so nothing sensitive is
 * committed to source control:
 *   LT_USERNAME    - your TestMu AI username
 *   LT_ACCESS_KEY  - your TestMu AI access key
 *
 * Browser/OS combination is injected per <test> block in testng.xml via
 * the "browser", "browserVersion" and "platform" parameters so the same
 * test classes run in parallel across multiple environments.
 */
public class BaseTest {

    protected WebDriver driver;
    private static final String GRID_URL = "https://hub.lambdatest.com/wd/hub";
    protected static final String BASE_URL = "https://www.testmuai.com/selenium-playground/";

    @Parameters({"browser", "browserVersion", "platform"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(String browser, String browserVersion, String platform, ITestResult result) throws MalformedURLException {

        String username = System.getenv("LT_USERNAME");
        String accessKey = System.getenv("LT_ACCESS_KEY");

        if (username == null || accessKey == null) {
            throw new IllegalStateException(
                "LT_USERNAME and LT_ACCESS_KEY environment variables must be set. " +
                "Get these from your TestMu AI Profile page.");
        }

        MutableCapabilities browserOptions = new MutableCapabilities();
        browserOptions.setCapability("browserName", browser);
        browserOptions.setCapability("browserVersion", browserVersion);
        browserOptions.setCapability("platformName", platform);

        // TestMu AI (LT:Options) - enables network logs, console logs,
        // video recording and screenshots for every test run as required
        // by the assignment's "Important Notes".
        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("build", "Selenium101-Certification-Build");
        ltOptions.put("name", result.getMethod().getMethodName() + " | " + browser + " " + browserVersion + " " + platform);
        ltOptions.put("platformName", platform);
        ltOptions.put("network", true);      // network logs
        ltOptions.put("video", true);        // video recording
        ltOptions.put("visual", true);       // step-by-step screenshots
        ltOptions.put("console", true);      // browser console logs
        ltOptions.put("w3c", true);
        ltOptions.put("selenium_version", "4.23.0");

        browserOptions.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(new URL(GRID_URL), browserOptions);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            try {
                // Report pass/fail status back to the TestMu AI dashboard
                String status = result.isSuccess() ? "passed" : "failed";
                ((RemoteWebDriver) driver).executeScript("lambda-status=" + status);
            } catch (Exception ignored) {
                // Non-fatal: don't fail teardown because the status script failed
            } finally {
                driver.quit();
            }
        }
    }
}
