package SampleTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

public class baseTest {
	protected static WebDriver driver;

	@BeforeSuite
	public void startBrowser() {
		// System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.ultraviolette.com/signin");
	}

//	@AfterSuite
//	public void stopBrowser() {
//		if (driver != null) {
//			driver.quit();
//		}
	//}
}
