package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Test Scenario 3: Input Form Submit
 *
 * 1. Open TestMu AI Selenium Playground and click "Input Form Submit".
 * 2. Click "Submit" with an empty form and assert the native
 *    "Please fill in this field." validation message on the Name field.
 * 3. Fill Name, Email, Password, Company, Website, City, Address 1/2,
 *    State, Zip, and select Country "United States" by visible text.
 * 4. Click "Submit" and validate the success message.
 *
 * Locator strategies used: xpath, cssSelector, id, name (4+ different locators).
 */
public class InputFormSubmitTest extends BaseTest {

    @Test(description = "Validate required-field message and successful submission of the Input Form")
    public void testInputFormSubmit() {
        driver.get(BASE_URL);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Locator 1: xpath
        driver.findElement(By.xpath("//a[normalize-space()='Input Form Submit']")).click();

        WebElement submitButton = driver.findElement(By.cssSelector("form#seleniumform button[type='submit']"));

        // Step 2: click Submit with the form empty
        submitButton.click();

        // Step 3: assert the native HTML5 required-field validation message on Name
        WebElement nameField = driver.findElement(By.id("name"));
        String validationMessage = nameField.getAttribute("validationMessage");
        Assert.assertEquals(validationMessage, "Please fill in this field.",
                "Expected the browser's native required-field validation message on the Name field.");

        // Step 4: fill in Name, Email and the remaining fields
        nameField.sendKeys("Jordan Automation");

        // Locator 2: cssSelector, scoped by form id + name attribute
        driver.findElement(By.cssSelector("form#seleniumform input[name='email']")).sendKeys("jordan.automation@example.com");
        driver.findElement(By.cssSelector("form#seleniumform input[name='password']")).sendKeys("P@ssw0rd123");
        driver.findElement(By.id("company")).sendKeys("Acme QA Solutions");
        driver.findElement(By.id("websitename")).sendKeys("https://www.acme-qa-solutions.example");

        // Step 5: select Country using the visible text property
        WebElement countryDropdown = driver.findElement(By.cssSelector("select[name='country']"));
        new Select(countryDropdown).selectByVisibleText("United States");

        driver.findElement(By.id("inputCity")).sendKeys("San Francisco");
        driver.findElement(By.cssSelector("[placeholder='Address 1']")).sendKeys("123 Market Street");
        driver.findElement(By.cssSelector("[placeholder='Address 2']")).sendKeys("Suite 400");
        driver.findElement(By.id("inputState")).sendKeys("California");
        driver.findElement(By.id("inputZip")).sendKeys("94103");

        // Step 6: submit the completed form
        submitButton.click();

        // Step 7: validate the success message
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Thanks for contacting us')]")));

        Assert.assertTrue(successMessage.getText().contains(
                "Thanks for contacting us, we will get back to you shortly."),
                "Success message was not displayed after submitting the completed form.");
    }
}
