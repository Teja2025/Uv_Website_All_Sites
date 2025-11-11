package india;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
public class PageMetaValidator {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		// List of URLs to validate
		List<String> urls = Arrays.asList(

				"https://www.ultraviolette.com",
				"https://www.ultraviolette.com/f77",
				"https://www.ultraviolette.com/tesseract",
				"https://www.ultraviolette.com/shockwave",
				"https://www.ultraviolette.com/configure",
				"https://www.ultraviolette.com/smarttech",
				"https://www.ultraviolette.com/f99",
				"https://www.ultraviolette.com/squadron",
				"https://www.ultraviolette.com/location",
				"https://www.ultraviolette.com/about",
				"https://www.ultraviolette.com/press",
				"https://www.ultraviolette.com/limited",
				"https://www.ultraviolette.com/careers",
				"https://www.ultraviolette.com/signin",
				"https://www.ultraviolette.com/deliverydetails",
				"https://www.ultraviolette.com/profile",
				"https://www.ultraviolette.com/testride",
				"https://www.ultraviolette.com/enquiry",
				"https://www.ultraviolette.com/f99/enquiry",
				"https://www.ultraviolette.com/faq",
				"https://www.ultraviolette.com/contact",
				"https://ultraviolette.typeform.com/retail?typeform-source=www.ultraviolette.com",
				"https://airspace.ultraviolette.com",
				"https://airspace.ultraviolette.com/collections/uv-accessories",
				"https://www.ultraviolette.com/f99/enquiry/thankyou",
				"https://www.ultraviolette.com/thanks",
				"https://www.ultraviolette.com/enquiry/thankyou",
				"https://www.ultraviolette.com/squadron/leaderboard",
			    "https://www.ultraviolette.com/squadron/wallpaper",
				"https://www.ultraviolette.com/summary"
				);

		for (String url : urls) {
			try {
				driver.get(url);
				Thread.sleep(3000);
				System.out.println("--------------------------------------------------");
				System.out.println("URL: " + url);

				// Get and print title
				String title = driver.getTitle();
				if (title != null && !title.isEmpty()) {
					System.out.println("Page Title: " + title);
				} else {
					System.out.println("Page title is missing.");
				}

				// Get and print meta description

				List<WebElement> metaTags = driver.findElements(By.xpath("//meta[@name='description']"));
				if (!metaTags.isEmpty()) {
					String description = metaTags.get(0).getAttribute("content");
					if (description != null && !description.isEmpty()) {
						System.out.println("Meta Description: " + description);
					} else {
						System.out.println("Meta description is empty.");
					}
				} else {
					System.out.println("Meta description tag not found.");
				}


			} catch (Exception e) {
				//System.out.println("Error processing URL: " + url);
				//System.out.println("Message: " + e.getMessage());
			}
			System.out.println("--------------------------------------------------");
		}

		// Close the browser
		driver.quit();
	}
}



