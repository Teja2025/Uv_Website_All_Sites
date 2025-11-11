package india; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class Canonical_Tags {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();


		List<String> urls = Arrays.asList(


				//INDIA 

				"https://www.ultraviolette.com",
				"https://www.ultraviolette.com/contact",
				"https://www.ultraviolette.com/tesseract",
				"https://www.ultraviolette.com/careers",
				"https://www.ultraviolette.com/configure",
				"https://www.ultraviolette.com/faq",
				"https://www.ultraviolette.com/smarttech",
				"https://www.ultraviolette.com/f99",
				"https://www.ultraviolette.com/limited",
				"https://www.ultraviolette.com/testride",
				"https://www.ultraviolette.com/shockwave",
				"https://www.ultraviolette.com/press",
				"https://www.ultraviolette.com/signin",
				"https://www.ultraviolette.com/squadron",
				"https://www.ultraviolette.com/about",
				"https://www.ultraviolette.com/f77",
				"https://www.ultraviolette.com/location",
				"https://www.ultraviolette.com/enquiry",

				//NEPAL

				"https://www.ultraviolette.com/np",
				"https://www.ultraviolette.com/np/tesseract",
				"https://www.ultraviolette.com/np/shockwave",
				"https://www.ultraviolette.com/np/press",
				"https://www.ultraviolette.com/np/f99",
				"https://www.ultraviolette.com/np/faq",
				"https://www.ultraviolette.com/np/testride",
				"https://www.ultraviolette.com/np/careers",
				"https://www.ultraviolette.com/np/smarttech",
				"https://www.ultraviolette.com/np/configure",
				"https://www.ultraviolette.com/np/contact",
				"https://www.ultraviolette.com/np/enquiry",
				"https://www.ultraviolette.com/np/about",
				"https://www.ultraviolette.com/np/signin",
				"https://www.ultraviolette.com/np/location",
				"https://www.ultraviolette.com/np/f77",

				//GERMANY

				"https://www.ultraviolette.com/de",
				"https://www.ultraviolette.com/de/press",
				"https://www.ultraviolette.com/de/f99",
				"https://www.ultraviolette.com/de/faq",
				"https://www.ultraviolette.com/de/testride",
				"https://www.ultraviolette.com/de/smarttech",
				"https://www.ultraviolette.com/de/configure",
				"https://www.ultraviolette.com/de/contact",
				"https://www.ultraviolette.com/de/enquiry",
				"https://www.ultraviolette.com/de/about",
				"https://www.ultraviolette.com/de/signin",
				"https://www.ultraviolette.com/de/location",
				"https://www.ultraviolette.com/de/f77",


				//ITALY

				"https://www.ultraviolette.com/it",
				"https://www.ultraviolette.com/it/press",
				"https://www.ultraviolette.com/it/f99",
				"https://www.ultraviolette.com/it/faq",
				"https://www.ultraviolette.com/it/testride",
				"https://www.ultraviolette.com/it/smarttech",
				"https://www.ultraviolette.com/it/configure",
				"https://www.ultraviolette.com/it/contact",
				"https://www.ultraviolette.com/it/enquiry",
				"https://www.ultraviolette.com/it/about",
				"https://www.ultraviolette.com/it/signin",
				"https://www.ultraviolette.com/it/location",
				"https://www.ultraviolette.com/it/f77",

				//NETHERLANDS

				"https://www.ultraviolette.com/nl",
				"https://www.ultraviolette.com/nl/press",
				"https://www.ultraviolette.com/nl/f99",
				"https://www.ultraviolette.com/nl/faq",
				"https://www.ultraviolette.com/nl/testride",
				"https://www.ultraviolette.com/nl/smarttech",
				"https://www.ultraviolette.com/nl/configure",
				"https://www.ultraviolette.com/nl/contact",
				"https://www.ultraviolette.com/nl/enquiry",
				"https://www.ultraviolette.com/nl/about",
				"https://www.ultraviolette.com/nl/signin",
				"https://www.ultraviolette.com/nl/location",
				"https://www.ultraviolette.com/nl/f77",

				//UNITED KINGDOM

				"https://www.ultraviolette.com/uk",
				"https://www.ultraviolette.com/uk/press",
				"https://www.ultraviolette.com/uk/f99",
				"https://www.ultraviolette.com/uk/faq",
				"https://www.ultraviolette.com/uk/testride",
				"https://www.ultraviolette.com/uk/smarttech",
				"https://www.ultraviolette.com/uk/configure",
				"https://www.ultraviolette.com/uk/contact",
				"https://www.ultraviolette.com/uk/enquiry",
				"https://www.ultraviolette.com/uk/about",
				"https://www.ultraviolette.com/uk/signin",
				"https://www.ultraviolette.com/uk/location",
				"https://www.ultraviolette.com/uk/f77",

				//IRELAND

				"https://www.ultraviolette.com/ie",
				"https://www.ultraviolette.com/ie/press",
				"https://www.ultraviolette.com/ie/f99",
				"https://www.ultraviolette.com/ie/faq",
				"https://www.ultraviolette.com/ie/testride",
				"https://www.ultraviolette.com/ie/smarttech",
				"https://www.ultraviolette.com/ie/configure",
				"https://www.ultraviolette.com/ie/contact",
				"https://www.ultraviolette.com/ie/enquiry",
				"https://www.ultraviolette.com/ie/about",
				"https://www.ultraviolette.com/ie/signin",
				"https://www.ultraviolette.com/ie/location",
				"https://www.ultraviolette.com/ie/f77",

				//BELGIUM

				"https://www.ultraviolette.com/be",
				"https://www.ultraviolette.com/be/press",
				"https://www.ultraviolette.com/be/f99",
				"https://www.ultraviolette.com/be/faq",
				"https://www.ultraviolette.com/be/testride",
				"https://www.ultraviolette.com/be/smarttech",
				"https://www.ultraviolette.com/be/configure",
				"https://www.ultraviolette.com/be/contact",
				"https://www.ultraviolette.com/be/enquiry",
				"https://www.ultraviolette.com/be/about",
				"https://www.ultraviolette.com/be/signin",
				"https://www.ultraviolette.com/be/location",
				"https://www.ultraviolette.com/be/f77",

				//FRANCE

				"https://www.ultraviolette.com/fr",
				"https://www.ultraviolette.com/fr/press",
				"https://www.ultraviolette.com/fr/f99",
				"https://www.ultraviolette.com/fr/faq",
				"https://www.ultraviolette.com/fr/testride",
				"https://www.ultraviolette.com/fr/smarttech",
				"https://www.ultraviolette.com/fr/configure",
				"https://www.ultraviolette.com/fr/contact",
				"https://www.ultraviolette.com/fr/enquiry",
				"https://www.ultraviolette.com/fr/about",
				"https://www.ultraviolette.com/fr/signin",
				"https://www.ultraviolette.com/fr/location",
				"https://www.ultraviolette.com/fr/f77",

				//SPAIN

				"https://www.ultraviolette.com/es",
				"https://www.ultraviolette.com/es/press",
				"https://www.ultraviolette.com/es/f99",
				"https://www.ultraviolette.com/es/faq",
				"https://www.ultraviolette.com/es/testride",
				"https://www.ultraviolette.com/es/smarttech",
				"https://www.ultraviolette.com/es/configure",
				"https://www.ultraviolette.com/es/contact",
				"https://www.ultraviolette.com/es/enquiry",
				"https://www.ultraviolette.com/es/about",
				"https://www.ultraviolette.com/es/signin",
				"https://www.ultraviolette.com/es/location",
				"https://www.ultraviolette.com/es/f77",

				//PORTUGAL

				"https://www.ultraviolette.com/pt",
				"https://www.ultraviolette.com/pt/press",
				"https://www.ultraviolette.com/pt/f99",
				"https://www.ultraviolette.com/pt/faq",
				"https://www.ultraviolette.com/pt/testride",
				"https://www.ultraviolette.com/pt/smarttech",
				"https://www.ultraviolette.com/pt/configure",
				"https://www.ultraviolette.com/pt/contact",
				"https://www.ultraviolette.com/pt/enquiry",
				"https://www.ultraviolette.com/pt/about",
				"https://www.ultraviolette.com/pt/signin",
				"https://www.ultraviolette.com/pt/location",
				"https://www.ultraviolette.com/pt/f77"

				);


		for (String url : urls)
		{
			System.out.println("Checking URL: " + url);

			try {
				driver.get(url);
				Thread.sleep(3000); // Basic wait for JS to load canonical tag

				// Use findElements to avoid NoSuchElementException
				List<WebElement> canonicalTags = driver.findElements(By.xpath("//link[@rel='canonical']"));

				if (!canonicalTags.isEmpty()) {
					// Canonical tag found
					String canonicalHref = canonicalTags.get(0).getAttribute("href");
					System.out.println("Canonical Tag: " + canonicalHref);
				} else {
					// Canonical tag not found
					System.out.println("Canonical tag not found on this page.");
				}

			} catch (Exception e) { 
				// Handle page load or browser errors
				//System.out.println("Error loading the page: " + url);
				//e.printStackTrace();
				//(without also it works)
			}

			System.out.println("------------------------------------");
		}

		driver.quit();
	}
}






