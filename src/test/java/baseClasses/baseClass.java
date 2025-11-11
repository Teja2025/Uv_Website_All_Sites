package baseClasses;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.Set;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class baseClass {

	public static WebDriver driver;
	public Logger logger;   //Log4j
	//	 public static ThreadLocal<WebDriver> tdriver = new ThreadLocal<WebDriver>();

	// 	public Properties p;

	@BeforeClass(groups= {"Sanity","Regression","Master","DataDriven"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException {

		logger=(Logger) LogManager.getLogger(this.getClass());

		// Loading config.properties file
		//		FileReader file = new FileReader("src/test/resources/config.properties");
		//		p = new Properties();
		//		p.load(file);


		System.out.println("Operating System: " + os);  // Prints the OS value, it can be passed or default to "Windows"

		// Initialize WebDriver based on the browser parameter
		switch (br.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		default:
			System.out.println("Invalid browser name..");
			return ;
		}

		// Configure WebDriver
		//		driver.get("https://www.ultraviolette.com");
		//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//		//driver.get(p.getProperty("url1"));  // Reading URL from properties file
				driver.manage().window().maximize();
		//	    tdriver.set(driver); // Store the driver in ThreadLocal

	}

	//	public static synchronized WebDriver getDriver() {
	//		return tdriver.get();
	//	}

	//	@AfterClass(groups= {"Sanity","Regression","Master","DataDriven"})
	//	public void tearDown() {
	//		if (driver != null) {
	//			driver.quit();
	//		}
	//	}


	public String randomeString()
	{
		String generatedstring=RandomStringUtils.randomAlphabetic(5);
		return generatedstring ;

	}
	public String randomeNumber()
	{
		String generatednumber=RandomStringUtils.randomNumeric(10);
		return generatednumber;

	}
	public String randomeAlphaNumberic()
	{
		String generatedstring=RandomStringUtils.randomAlphabetic(3);
		String generatednumber=RandomStringUtils.randomNumeric(3);
		return (generatedstring+"@"+generatednumber);

	}


	public String captureScreenshot(String tname) throws IOException
	{
		String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScrenshot =(TakesScreenshot) driver;
		File sourceFile=takesScrenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath=System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timestamp + ".png";
		File targetFile=new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return  targetFilePath;

	}

	public void parentToSwitch(WebElement element) throws InterruptedException
	{
		String parentWindow = driver.getWindowHandle();
		System.out.println("parent window id is :" + parentWindow);
		element.click();
		Thread.sleep(3000);
		Set<String> childWindows =driver.getWindowHandles();
		for (String childWindow : childWindows) 
		{
			System.out.println(childWindow);
			if(!childWindow.equals(parentWindow))
			{
				driver.switchTo().window(parentWindow);
			}
		}
	}

	// Helper method to scroll to an element
	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void navigateback()
	{
		driver.navigate().back();
	}

	public void refresh()
	{
		driver.navigate().refresh();
	}

	public void alertCancel()
	{
		try{
			Alert alert = driver.switchTo().alert();
			alert.dismiss();
		}
		catch (NoAlertPresentException e) {
			System.out.println("No alert appeared within the wait time.");
		}
	}

	public void alertOk()
	{  
		try {
			Alert alert = driver.switchTo().alert();
			alert.accept();
		}

		catch (NoAlertPresentException e) {
			System.out.println("No alert appeared within the wait time.");
		}
	}
	public void robot() throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ALT);
		robot.keyPress(KeyEvent.VK_F4);  
		robot.keyRelease(KeyEvent.VK_F4);
		robot.keyRelease(KeyEvent.VK_ALT);
	}

	public void robotclass() throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ESCAPE);
		robot.keyRelease(KeyEvent.VK_ESCAPE);
	}


	// Wait until a WebElement is visible
	public void waitForElementToBeVisible(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	// waitForElementToBeVisible(footerLinks.About_Us);

	// Wait until a WebElement is Clickable
	public void waitForElementToBeClickable(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	// waitForElementToBeClickable(footerLinks.About_Us);


	//	 Wait until an element located by a By selector is visible
	//	   public void waitForElementToBeVisibleByLocator(By locator) {
	//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//	    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	//	}

}