package testCases;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObjects.NewLocationPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class NewLocationTest extends baseClass {
	
	NewLocationPage newLocationPage;
	
	@BeforeClass
	public void setup() {
		driver.get("https://www.ultraviolette.com/location");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		newLocationPage=new NewLocationPage(driver);
	}
	
	
//	@Test(description="The actual page title perfectly matches the expected page title.",priority=0)
//	@Feature("PageTitle")
//	@Description("The actual page title perfectly matches the expected page title.")
//	public void PageTitle()
//	{
//		newLocationPage.pageTitle();
//	}
	
	@Test(description="The actual page heading perfectly matches the expected page heading.",priority=0)
	@Feature("PageHeading")
	@Description("The actual page heading perfectly matches the expected page heading.")
	public void Uv_Space_Station_ArrowButtons() throws InterruptedException
	{

		for(int i=2; i<=2; i++)  {

			waitForElementToBeVisible(newLocationPage.Uv_Space_Station_Farword_Arrow);
			waitForElementToBeClickable(newLocationPage.Uv_Space_Station_Farword_Arrow);
		newLocationPage.uv_Space_Station_Farword_Arrow();
		Thread.sleep(3000);
	}
	
		for(int i=2; i<=2; i++)  {
			waitForElementToBeVisible(newLocationPage.Uv_Space_Station_Backword_Arrow);
			waitForElementToBeClickable(newLocationPage.Uv_Space_Station_Backword_Arrow);
		newLocationPage.uv_Space_Station_Backword_Arrow() ;
		Thread.sleep(3000);
	}}
	
		@Test(description=".",priority=1)
		@Feature("")
		@Description(".")
		public void Enter_The_Space() throws InterruptedException
		{
			waitForElementToBeVisible(newLocationPage.Enter_The_Space);
			waitForElementToBeClickable(newLocationPage.Enter_The_Space);
			newLocationPage.enter_The_Space();
			Thread.sleep(4000);
			newLocationPage.close_Button();
			
		}
	
		@Test(description=".",priority=2)
		@Feature("")
		@Description(".")
		public void test_Ride_Now() throws InterruptedException
		{
			waitForElementToBeVisible(newLocationPage.Test_Ride_Now);
			waitForElementToBeClickable(newLocationPage.Test_Ride_Now);
			newLocationPage.test_Ride_Now();
			Thread.sleep(3000);
			navigateback();
		}
		
		@Test(description="The actual page heading perfectly matches the expected page heading.",priority=3)
		@Feature("PageHeading")
		@Description("The actual page heading perfectly matches the expected page heading.")
		public void TechDesign_Lifestyle_ArrowButtons() throws InterruptedException
		{
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(0,4500)");
			for(int i=2; i<=2; i++)  {

				
				waitForElementToBeClickable(newLocationPage.TechDesign_Lifestyle_Farword_Arrow);
			newLocationPage.techDesign_Lifestyle_Farword_Arrow();
			Thread.sleep(4000);
		}
		
			for(int i=2; i<=2; i++)  {
			
				waitForElementToBeClickable(newLocationPage.TechDesign_Lifestyle_Backword_Arrow);
			newLocationPage.techDesign_Lifestyle_Backword_Arrow() ;
			Thread.sleep(4000);
		}}
		
		@Test(description=".",priority=4)
		@Feature("")
		@Description(".")
		public void Enquire_Now() throws InterruptedException
		{
			waitForElementToBeVisible(newLocationPage.Enquire_Now);
			waitForElementToBeClickable(newLocationPage.Enquire_Now);
			newLocationPage.enquire_Now();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}
		
		@Test(description=".",priority=5)
		@Feature("")
		@Description(".")
		public void Book_Your_F77() throws InterruptedException
		{
			waitForElementToBeVisible(newLocationPage.Book_Your_F77);
			waitForElementToBeClickable(newLocationPage.Book_Your_F77);
			newLocationPage.book_Your_F77();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
			
		}

}
