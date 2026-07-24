package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Scenario 2: Drag & Drop Sliders
 *
 * 1. Open TestMu AI Selenium Playground and click "Drag & Drop Sliders".
 * 2. Select the slider "Default value 15" and drag it to 95.
 * 3. Validate the range value shows 95.
 *
 * The slider is located relative to its "Default value 15" label rather
 * than a hard-coded id, so the test keeps working even if the page's
 * internal slider numbering changes.
 *
 * Locator strategies used: linkText, xpath (label-relative), xpath (sibling badge).
 */
public class DragDropSliderTest extends BaseTest {

    @Test(description = "Drag the 'Default value 15' slider to 95 and validate the displayed value")
    public void testDragSliderTo95() {
        driver.get(BASE_URL);

        // Locator 1: linkText
        driver.findElement(By.linkText("Drag & Drop Sliders")).click();

        // Locator 2: xpath - find the slider container by its "Default value 15" label,
        // then grab the range input inside that same container.
        WebElement sliderContainer = driver.findElement(
                By.xpath("//p[contains(normalize-space(.),'Default value 15')]/following-sibling::div[1]"));
        WebElement slider = sliderContainer.findElement(By.tagName("input"));

        int startValue = Integer.parseInt(slider.getAttribute("value"));
        int targetValue = 95;
        int sliderWidth = slider.getSize().getWidth();
        int min = Integer.parseInt(slider.getAttribute("min"));
        int max = Integer.parseInt(slider.getAttribute("max"));
        int offsetPixels = (int) Math.round(sliderWidth * ((double) (targetValue - startValue) / (max - min)));

        new Actions(driver)
                .clickAndHold(slider)
                .moveByOffset(offsetPixels, 0)
                .release()
                .build()
                .perform();

        // Locator 3: xpath - the teal badge showing the live value, right below the slider
        WebElement valueBadge = sliderContainer.findElement(By.xpath(".//following-sibling::*[1]"));
        String displayedValue = valueBadge.getText().trim();

        // Fall back to reading the input's own value attribute if the badge text
        // couldn't be parsed (keeps the assertion resilient to markup differences).
        int finalValue = displayedValue.matches("\\d+")
                ? Integer.parseInt(displayedValue)
                : Integer.parseInt(slider.getAttribute("value"));

        Assert.assertEquals(finalValue, targetValue,
                "Slider value after drag does not equal 95. Displayed: " + displayedValue);
    }
}
