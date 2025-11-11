package PageObjects;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import baseClasses.basePage;

public class RedirectCheckPage extends basePage {

    // constructor
    public RedirectCheckPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    @FindBy(name = "q") // This targets the Google search input field
    WebElement Google_Search;

    // Action Methods

    public void googleSearch(String searchTerm) {
        Google_Search.sendKeys(searchTerm);
     //   Google_Search.sendKeys(Keys.RETURN); // Simulate pressing Enter
    }
}



