package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Scenario 1: Simple Form Demo
 *
 * 1. Open TestMu AI Selenium Playground.
 * 2. Click "Simple Form Demo".
 * 3. Validate URL contains "simple-form-demo".
 * 4. Create a variable holding "Welcome to TestMu AI" and enter it in the
 *    "Enter Message" field.
 * 5. Click "Get Checked Value".
 * 6. Validate the same text is reflected under "Your Message:".
 *
 * Locator strategies used: linkText, cssSelector, xpath (3 different locators).
 */
public class SimpleFormDemoTest extends BaseTest {

    @Test(description = "Validate Simple Form Demo single input field reflects entered message")
    public void testSimpleFormDemoMessage() {
        driver.get(BASE_URL);

        // Locator 1: linkText
        WebElement simpleFormDemoLink = driver.findElement(By.linkText("Simple Form Demo"));
        simpleFormDemoLink.click();

        // Step 3: validate URL contains "simple-form-demo"
        Assert.assertTrue(driver.getCurrentUrl().contains("simple-form-demo"),
                "URL does not contain 'simple-form-demo'. Actual URL: " + driver.getCurrentUrl());

        // Step 4: variable for the string value
        String messageToEnter = "Welcome to TestMu AI";

        // Locator 2: cssSelector
        WebElement messageInput = driver.findElement(By.cssSelector("#user-message"));
        messageInput.clear();
        messageInput.sendKeys(messageToEnter);

        // Locator 3: xpath
        WebElement getCheckedValueBtn = driver.findElement(By.xpath("//button[text()='Get Checked Value']"));
        getCheckedValueBtn.click();

        // Step 7: validate the message shown under "Your Message:"
        WebElement yourMessagePanel = driver.findElement(By.id("display-message"));
        Assert.assertEquals(yourMessagePanel.getText().trim(), messageToEnter,
                "Displayed message does not match the entered message.");
    }
}
