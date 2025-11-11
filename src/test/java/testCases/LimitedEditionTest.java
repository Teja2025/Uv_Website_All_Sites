package testCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.LimitedEditionPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class LimitedEditionTest extends baseClass{
	
	LimitedEditionPage limitedEditionPage;
	
	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/limited");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		limitedEditionPage=new LimitedEditionPage(driver); 
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		limitedEditionPage.pageTitle();
	}

	
	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Scrolling1() throws InterruptedException
	{
		scrollToElement(limitedEditionPage.Escape_Velocity_Attained);
		Thread.sleep(3000);

	}
	
	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Scrolling2() throws InterruptedException
	{
		scrollToElement(limitedEditionPage.Space_Machines_Only);
		Thread.sleep(3000);

	}
	
	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Scrolling3() throws InterruptedException
	{
		scrollToElement(limitedEditionPage.Ultraviolette_F77);
		Thread.sleep(3000);

	}
	
	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Download_full_Specification() throws InterruptedException
	{
		waitForElementToBeClickable(limitedEditionPage.Download_full_Specification);
		parentToSwitch(limitedEditionPage.Download_full_Specification);
		Thread.sleep(3000);
		
	}
	
	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void space_Edition_Phone_Number() throws InterruptedException
	{
		waitForElementToBeClickable(limitedEditionPage.Space_Edition_Phone_Number);
		limitedEditionPage.space_Edition_Phone_Number("8154655tfhgj46");
		Thread.sleep(3000);
		limitedEditionPage.Space_Edition_Phone_Number.clear();
		Thread.sleep(3000);
		limitedEditionPage.space_Edition_Phone_Number("8152946392");
		Thread.sleep(3000);
		
	}
	
	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Notify_Button() throws InterruptedException
	{
		waitForElementToBeClickable(limitedEditionPage.Notify_Button);
		limitedEditionPage.notify_Button();
		Thread.sleep(3000);
		
	}
	
	

}
