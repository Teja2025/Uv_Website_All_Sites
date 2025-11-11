package testCases;

import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObjects.AboutPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
@Epic("AboutPage")

public class AboutTest extends baseClass
{
	AboutPage aboutpage;

	@BeforeClass
	public void setup() 
	{
		driver.get("https://www.ultraviolette.com/about");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		aboutpage= new AboutPage(driver);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority=0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		aboutpage.pageTitle();
	}
	
	@Test(description="The actual page heading perfectly matches the expected page heading.",priority=1)
	@Feature("PageHeading")
	@Description("The actual page heading perfectly matches the expected page heading.")
	public void PageHeading() throws InterruptedException
	{
		aboutpage. pageHeading();
		scrollToElement(aboutpage.Footer_Logo);
		Thread.sleep(3000);
		scrollToElement(aboutpage.Page_Heading);
		Thread.sleep(3000);
	}
}
