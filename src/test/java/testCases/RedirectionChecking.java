package testCases;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedirectionChecking {

	public static void main(String[] args) throws InterruptedException {


		// Initialize the WebDriver
		WebDriver driver = new ChromeDriver();

		// Maximize the browser window and set implicit wait time
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// Open Google
		driver.get("https://www.google.com");  

		// Find the Google search input field by name and send keys to it
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("ultraviolette");

		// Optionally, you can submit the search or click the search button if you need to proceed
		searchBox.submit();
		Thread.sleep(15000);

		WebElement ultraviolette=driver.findElement(By.xpath("//*[@id=\"rso\"]/div[1]/div/div/div/div/div/div/div/div[1]/div/span/a/div/div/div/div[2]/cite"));
		ultraviolette.click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Tesseract']")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='F77 Mach 2']")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Careers']")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='About']")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Locate Us']")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);

	}}