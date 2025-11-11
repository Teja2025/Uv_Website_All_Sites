package Try_Sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import baseClasses.basePage;

public class LocationDropdown extends basePage {

    // Constructor
    public LocationDropdown(WebDriver driver) {
        super(driver);
    }

    // Locators (use By for explicit waits)
    public By dropdownLocator = By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[3]/div[1]/div[1]");
    
    public By optionsLocator = By.xpath("//div[contains(@class,'absolute') and contains(@class,'overflow-y-scroll')]//div[contains(@class,'cursor-pointer')]");
}
