package SampleTest;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DropDownEnquiry
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.ultraviolette.com/enquiry");

        Actions action = new Actions(driver);

        // Step 1: Click the dropdown initially to get all option texts
        WebElement dropdown = driver.findElement(By.cssSelector("div[class='css-tvqo4t-placeholder']"));
        dropdown.click();
        Thread.sleep(1000);

        List<WebElement> initialOptions = driver.findElements(By.xpath("//div[@role='option']"));
        int optionCount = initialOptions.size();
        System.out.println("Number of options: " + optionCount);

        String[] optionTexts = new String[optionCount];
        for (int i = 0; i < optionCount; i++) {
            optionTexts[i] = initialOptions.get(i).getText();
        }

        // Step 2: Iterate through all options
        for (String text : optionTexts) {
            try {
                // Re-open the dropdown each time
//                WebElement freshDropdown = driver.findElement(By.cssSelector("div[class='css-tvqo4t-placeholder']"));
//                freshDropdown.click();
//                Thread.sleep(500);
//
//                // Re-fetch the options
//                List<WebElement> options = driver.findElements(By.xpath("//div[@role='option']"));

                boolean clicked = false;
                for (WebElement option : initialOptions) {
                    if (option.getText().trim().equalsIgnoreCase(text.trim())) {
                        System.out.println("Clicking: " + text);
                        option.click();
                        Thread.sleep(1000);
                        clicked = true;
                        break;
                    }
                }

                if (!clicked) {
                    System.out.println("Option not found: " + text);
                }

            } catch (Exception e) {
                System.out.println("Exception while selecting: " + text);
                e.printStackTrace();
            }
        }


	
		
//		Actions action = new Actions(driver);
//		WebElement dropdown = driver.findElement(By.xpath("//div[text()='SELECT ONE']"));
//		action.moveToElement(dropdown).click().build().perform();
//
//		List<WebElement> options = driver.findElements(By.xpath("//div[@role='option']"));
//		System.out.println("Number of options: " + options.size());
//
//		SelectOptionFromDropDown(options, "TESSERACT");
//	}
//
//	public static void SelectOptionFromDropDown(List<WebElement> options, String value) { 
//		for (WebElement option : options) 
//
//			if (option.getText().equalsIgnoreCase(value)) {
//				option.click();
//				break;
	
	
	}
}