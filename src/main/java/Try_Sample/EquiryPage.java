package Try_Sample;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class EquiryPage {

    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.ultraviolette.com/location");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By countryDropdownLocator = By.xpath("//body[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[3]/div[1]/div[1]");
        By countryOptionsLocator = By.xpath("//div[contains(@class,'absolute') and contains(@class,'overflow-y-scroll')]//div[contains(@class,'cursor-pointer')]");

        By stateDropdownLocator = By.xpath("(//div[@class='relative text-sm flex-1 text-black brutal false'])[1]");
        By stateOptionsLocator = By.xpath("//div[contains(@class,'absolute') and contains(@class,'overflow-y-scroll')]//div[contains(@class,'cursor-pointer')]");

        // Step 1: Get all country names
        WebElement countryDropdown = wait.until(ExpectedConditions.elementToBeClickable(countryDropdownLocator));
        countryDropdown.click();

        List<WebElement> initialCountryOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(countryOptionsLocator));
        ArrayList<String> countryNames = new ArrayList<>();
        for (WebElement option : initialCountryOptions) {
            String country = option.getText().trim();
            if (!country.isEmpty()) {
                countryNames.add(country);
            }
        }

        countryDropdown.click(); // Close dropdown

        // Step 2: Loop through each country
        for (String country : countryNames) {
            System.out.println("\nSelecting country: " + country);

            // Reopen country dropdown
            WebElement freshCountryDropdown = wait.until(ExpectedConditions.elementToBeClickable(countryDropdownLocator));
            freshCountryDropdown.click();

            String countryXpath = "//div[contains(@class,'absolute') and contains(@class,'overflow-y-scroll')]//div[contains(@class,'cursor-pointer') and normalize-space(text())='" + country + "']";
            WebElement currentCountry = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(countryXpath)));
            currentCountry.click();

            Thread.sleep(1000);

            // Open state dropdown
            WebElement stateDropdown = wait.until(ExpectedConditions.elementToBeClickable(stateDropdownLocator));
            stateDropdown.click();

            // Wait briefly to see if any state options appear
            List<WebElement> stateOptions;
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
                stateOptions = shortWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(stateOptionsLocator));
            } catch (Exception e) {
                System.out.println("  -> No states found for country: " + country);
                continue; // Skip to next country
            }

            // Extract state names (excluding "All States")
            ArrayList<String> stateNames = new ArrayList<>();
            for (WebElement stateOption : stateOptions) {
                String state = stateOption.getText().trim();
                if (!state.isEmpty() && !state.equalsIgnoreCase("All States")) {
                    stateNames.add(state);
                }
            }

            if (stateNames.isEmpty()) {
                System.out.println("  -> No selectable states for country: " + country);
                continue;
            }

            // Loop through state names
            for (String state : stateNames) {
                System.out.println("  -> State: " + state);

                stateDropdown = wait.until(ExpectedConditions.elementToBeClickable(stateDropdownLocator));
                stateDropdown.click();

                String stateXpath = "//div[contains(@class,'overflow-y-scroll')]//div[contains(@class,'cursor-pointer') and normalize-space(text())='" + state + "']";
                WebElement currentState = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(stateXpath)));
                currentState.click();

                Thread.sleep(1000);
            }
        }

        driver.quit();
    }
}
