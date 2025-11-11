package Try_Sample;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import baseClasses.BaseClass;

public class LocationDropdownTest extends BaseClass {

    LocationDropdown locationDropdown;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        driver.get("https://www.ultraviolette.com/location");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        locationDropdown = new LocationDropdown(driver);
    }

    @Test
    public void LocationTest() throws InterruptedException {

        // Wait for dropdown and click
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(locationDropdown.dropdownLocator));
        dropdown.click();

        // Wait for all options to be visible
        List<WebElement> options = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locationDropdown.optionsLocator));

        System.out.println("Total options found: " + options.size());

        // Store country names
        ArrayList<String> countryNames = new ArrayList<>();
        for (WebElement option : options) {
            String countryText = option.getText().trim();
            if (!countryText.isEmpty()) {
                countryNames.add(countryText);
                System.out.println("Country found: " + countryText);
            }
        }

        // Loop through each country and click
        for (String country : countryNames) {
            System.out.println("Clicking country: " + country);

            // Re-open dropdown each time
            dropdown = wait.until(ExpectedConditions.elementToBeClickable(locationDropdown.dropdownLocator));
            dropdown.click();

            // Dynamic XPath for country
            String optionXpath = "//div[contains(@class,'absolute') and contains(@class,'overflow-y-scroll')]"
                    + "//div[contains(@class,'cursor-pointer') and normalize-space(text())='" + country + "']";

            // Click country
            WebElement countryOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            countryOption.click();

            // Optional small delay
            Thread.sleep(2000);
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
