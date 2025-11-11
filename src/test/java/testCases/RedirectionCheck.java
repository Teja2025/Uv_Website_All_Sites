package testCases;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import PageObjects.RedirectCheckPage;
import baseClasses.baseClass;

public class RedirectionCheck extends baseClass {

	RedirectCheckPage redirectCheckPage;

	@BeforeClass
	public void setup() {
		driver.get("https://www.ultraviolette.com/de/f99/enquiry");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		redirectCheckPage = new RedirectCheckPage(driver);
	}

	//    @Test(description = "Perform Google Search", priority = 0)
	//    @Feature("SearchFunctionality")
	//    @Description("Searches for a term on Google and verifies the results page.")
	//    public void googleSearchTest() {
	//        redirectCheckPage.googleSearch("Ultraviolette");
	//    }
	public void countrydropdown() throws InterruptedException
	{ 
		WebElement dropdownToggle = driver.findElement(By.cssSelector(".dropdown-toggle"));
		dropdownToggle.click();
		Thread.sleep(1000); 


		List<WebElement> dropdownOptions = driver.findElements(By.cssSelector(".dropdown-menu .dropdown-item"));

		// Step 4: Print all values
		System.out.println("Dropdown values:");
		for (WebElement option : dropdownOptions) {
			System.out.println(option.getText());
		}
	}
}

