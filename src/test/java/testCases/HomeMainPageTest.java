package testCases;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.HomeMainPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class HomeMainPageTest extends baseClass{
	HomeMainPage homeMainPage;

	@BeforeClass
	public void setup() 
	{
		driver.get("https://www.ultraviolette.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		homeMainPage= new HomeMainPage(driver);
	}

/*	 @Test(description="The actual page title perfectly matches the expected page title.",priority=0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		homeMainPage.pageTitle();
	}


	@Test(description=".",priority=1)
	@Feature("")
	@Description(".")
	public void Superstreet_Explore_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line1);
		waitForElementToBeClickable(homeMainPage.Selector_Line1);
		homeMainPage.selector_Line1();
		waitForElementToBeVisible(homeMainPage.Superstreet_Explore_Button);
		waitForElementToBeClickable(homeMainPage.Superstreet_Explore_Button);
		homeMainPage.superstreet_Explore_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);

	}

	@Test(description=".",priority=2)
	@Feature("")
	@Description(".")
	public void Superstreet_Configure_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line1);
		waitForElementToBeClickable(homeMainPage.Selector_Line1);
		homeMainPage.selector_Line1();
		waitForElementToBeVisible(homeMainPage.Superstreet_Configure_Button);
		waitForElementToBeClickable(homeMainPage.Superstreet_Configure_Button);
		homeMainPage.superstreet_Configure_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=3)
	@Feature("")
	@Description(".")
	public void F77mach2_Explore_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line2);
		waitForElementToBeClickable(homeMainPage.Selector_Line2);
		homeMainPage.selector_Line2();
		waitForElementToBeVisible(homeMainPage.F77mach2_Explore_Button);
		waitForElementToBeClickable(homeMainPage.F77mach2_Explore_Button);
		homeMainPage.f77mach2_Explore_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=4)
	@Feature("")
	@Description(".")
	public void F77mach2_Configure_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line2);
		waitForElementToBeClickable(homeMainPage.Selector_Line2);
		homeMainPage.selector_Line2();
		waitForElementToBeVisible(homeMainPage.F77mach2_Configure_Button);
		waitForElementToBeClickable(homeMainPage.F77mach2_Configure_Button);
		homeMainPage.f77mach2_Configure_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}



	@Test(description=".",priority=5)
	@Feature("")
	@Description(".")
	public void Tesseract_Explore_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line3);
		waitForElementToBeClickable(homeMainPage.Selector_Line3);
		homeMainPage.selector_Line3();
		waitForElementToBeVisible(homeMainPage.Tesseract_Explore_Button);
		waitForElementToBeClickable(homeMainPage.Tesseract_Explore_Button);
		homeMainPage.tesseract_Explore_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=6)
	@Feature("")
	@Description(".")
	public void Tesseract_Prebook_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line3);
		waitForElementToBeClickable(homeMainPage.Selector_Line3);
		homeMainPage.selector_Line3();
		waitForElementToBeVisible(homeMainPage.Tesseract_Prebook_Button);
		waitForElementToBeClickable(homeMainPage.Tesseract_Prebook_Button);
		homeMainPage.tesseract_Prebook_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}



	@Test(description=".",priority=7)
	@Feature("")
	@Description(".")
	public void Shockwave_Explore_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line4);
		waitForElementToBeClickable(homeMainPage.Selector_Line4);
		homeMainPage.selector_Line4();
		waitForElementToBeVisible(homeMainPage.Shockwave_Explore_Button);
		waitForElementToBeClickable(homeMainPage.Shockwave_Explore_Button);
		homeMainPage.shockwave_Explore_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	} 

	@Test(description=".",priority=8)
	@Feature("")
	@Description(".")
	public void Shockwave_Prebook_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Selector_Line4);
		waitForElementToBeClickable(homeMainPage.Selector_Line4);
		homeMainPage.selector_Line4();
		waitForElementToBeVisible(homeMainPage.Shockwave_Prebook_Button);
		waitForElementToBeClickable(homeMainPage.Shockwave_Prebook_Button);
		homeMainPage.shockwave_Prebook_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	} */

	@Test(description=".",priority=0)
	@Feature("")
	@Description(".")
	public void TestRideNow_Button() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.TestRideNow_Button);
		waitForElementToBeClickable(homeMainPage.TestRideNow_Button);
		homeMainPage.testRideNow_Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);

	} 

	@Test(description=".",priority=1)
	@Feature("")
	@Description(".")
	public void Superstreet_Configure() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Superstreet_Configure);
		waitForElementToBeClickable(homeMainPage.Superstreet_Configure);
		homeMainPage.superstreet_Configure();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description=".",priority=2)
	@Feature("")
	@Description(".")
	public void Mach2_Configure() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Mach2_Configure);
		waitForElementToBeClickable(homeMainPage.Mach2_Configure);
		homeMainPage.mach2_Configure();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description=".",priority=3)
	@Feature("")
	@Description(".")
	public void Superstreet_Testride() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Superstreet_Testride);
		waitForElementToBeClickable(homeMainPage.Superstreet_Testride);
		homeMainPage.superstreet_Testride();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description=".",priority=4)
	@Feature("")
	@Description(".")
	public void Mach2_Testride() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Mach2_Testride);
		waitForElementToBeClickable(homeMainPage.Mach2_Testride);
		homeMainPage.mach2_Testride();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description=".",priority=5)
	@Feature("")
	@Description(".")
	public void Tesseract_Prebook() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Tesseract_Prebook);
		waitForElementToBeClickable(homeMainPage.Tesseract_Prebook);
		homeMainPage.tesseract_Prebook();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description=".",priority=6)
	@Feature("")
	@Description(".")
	public void Shockwave_Prebook() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Shockwave_Prebook);
		waitForElementToBeClickable(homeMainPage.Shockwave_Prebook);
		homeMainPage.shockwave_Prebook();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description=".",priority=7)
	@Feature("")
	@Description(".")
	public void geek_Out() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Geek_Out);
		waitForElementToBeClickable(homeMainPage.Geek_Out);
		homeMainPage.geek_Out();
		Thread.sleep(4000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=8)
	@Feature("Advanced 5levels of safety 1st video play button")
	@Description("The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void  Advanced_5Levels_Of_Safety_1st_Video()throws InterruptedException 
	{
		waitForElementToBeVisible(homeMainPage.Advanced_5Levels_Of_Safety_1st_Video);
		waitForElementToBeClickable(homeMainPage.Advanced_5Levels_Of_Safety_1st_Video);
		homeMainPage. advanced_5Levels_Of_Safety_1st_Video();
		Thread.sleep(3000);
		waitForElementToBeClickable(homeMainPage.Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button);
		homeMainPage.advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button();
		Thread.sleep(3000);
	}

	@Test(description="The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=9)
	@Feature("Advanced 5levels of safety 2nd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety2ndVideo()throws InterruptedException 
	{

		waitForElementToBeVisible(homeMainPage.Advanced_5Levels_Of_Safety_2nd_Video);
		waitForElementToBeClickable(homeMainPage.Advanced_5Levels_Of_Safety_2nd_Video);
		homeMainPage.advanced_5Levels_Of_Safety_2nd_Video();
		Thread.sleep(3000);
		waitForElementToBeClickable(homeMainPage.Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button);
		homeMainPage.advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=10)
	@Feature("Advanced 5levels of safety 3rd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety3rdVideo()throws InterruptedException 
	{

		waitForElementToBeVisible(homeMainPage.Advanced_5Levels_Of_Safety_3rd_Video);
		waitForElementToBeClickable(homeMainPage.Advanced_5Levels_Of_Safety_3rd_Video);
		homeMainPage.advanced_5Levels_Of_Safety_3rd_Video();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=11)
	@Feature("Advanced 5levels of safety 4th video play button")
	@Description("The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety4rdVideo()throws InterruptedException 
	{

		waitForElementToBeVisible(homeMainPage.Advanced_5Levels_Of_Safety_4th_Video);
		waitForElementToBeClickable(homeMainPage.Advanced_5Levels_Of_Safety_4th_Video);
		homeMainPage.advanced_5Levels_Of_Safety_4th_Video();
		Thread.sleep(3000);
		for(int i=1;i<=2;i++) {
			waitForElementToBeVisible(homeMainPage.Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button);
			waitForElementToBeClickable(homeMainPage.Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button);
			homeMainPage.advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button();
			Thread.sleep(3000);
		}

	}


	@Test(description=".",priority=12)
	@Feature("")
	@Description(".")
	public void Explore_Charging() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(7000,9000)");
		waitForElementToBeVisible(homeMainPage.Explore_Charging);
		waitForElementToBeClickable(homeMainPage.Explore_Charging);
		homeMainPage.explore_Charging();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=13)
	@Feature("")
	@Description(".")
	public void charging_Simplified_Video_Button() throws InterruptedException
	{

		waitForElementToBeVisible(homeMainPage.Charging_Simplified_Video_Button);
		waitForElementToBeClickable(homeMainPage.Charging_Simplified_Video_Button);
		homeMainPage.charging_Simplified_Video_Button();
		Thread.sleep(3000);
		waitForElementToBeVisible(homeMainPage.Charging_Simplified_Forward_Button);
		waitForElementToBeClickable(homeMainPage.Charging_Simplified_Forward_Button);
		homeMainPage.charging_Simplified_Forward_Button();
		Thread.sleep(3000);
		waitForElementToBeVisible(homeMainPage.Charging_Simplified_Backward_Button);
		waitForElementToBeClickable(homeMainPage.Charging_Simplified_Backward_Button);
		homeMainPage.charging_Simplified_Backward_Button();
		Thread.sleep(3000);
	}


	@Test(description=".",priority=14)
	@Feature("")
	@Description(".")
	public void Discover_Violette_Ai() throws InterruptedException
	{

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(9000,11000)");
		waitForElementToBeVisible(homeMainPage.Discover_Violette_Ai);
		waitForElementToBeClickable(homeMainPage.Discover_Violette_Ai);
		homeMainPage.discover_Violette_Ai();
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=15)
	@Feature("")
	@Description(".")
	public void connected_Experince_Forword_Arrow() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Connected_Experince_Forward_Arrow);
		waitForElementToBeClickable(homeMainPage.Connected_Experince_Forward_Arrow);
		for(int i=0; i<=3; i++) {
			homeMainPage.connected_Experince_Forword_Arrow();
			Thread.sleep(3000);
		}
	}

	@Test(description=".",priority=16)
	@Feature("")
	@Description(".")
	public void Connected_Experince_Backword_Arrow() throws InterruptedException
	{
		waitForElementToBeVisible(homeMainPage.Connected_Experince_Backward_Arrow);
		waitForElementToBeClickable(homeMainPage.Connected_Experince_Backward_Arrow);
		for(int i=0; i<=3; i++) {
			homeMainPage.connected_Experince_Backword_Arrow();
			Thread.sleep(3000);
		}
	}


		@Test(description=".",priority=17)
		@Feature("")
		@Description(".")
		public void Expanding_Globally_Turkey() throws InterruptedException
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(12000,15000)");
			scrollToElement(homeMainPage.Expanding_Globally_Turkey);
			Thread.sleep(4000);
			waitForElementToBeVisible(homeMainPage.Expanding_Globally_Turkey);
			Thread.sleep(3000);
			waitForElementToBeClickable(homeMainPage.Expanding_Globally_Turkey);
			homeMainPage.expanding_Globally_Turkey();
			Thread.sleep(3000);
		}
	
		@Test(description=".",priority=18)
		@Feature("")
		@Description(".")
		public void expanding_Globally_India() throws InterruptedException
		{
			waitForElementToBeVisible(homeMainPage.Expanding_Globally_India);
			waitForElementToBeClickable(homeMainPage.Expanding_Globally_India);
			homeMainPage.expanding_Globally_India();
			Thread.sleep(3000);
			homeMainPage.expanding_Globally_Farword_Arrow_Button();
			Thread.sleep(3000);
			homeMainPage.expanding_Globally_Backword_Arrow_Button();
			Thread.sleep(3000);
		}
	
		@Test(description=".",priority=19)
		@Feature("")
		@Description(".")
		public void Expanding_Globally_Europe() throws InterruptedException
		{
			waitForElementToBeVisible(homeMainPage.Expanding_Globally_Europe);
			waitForElementToBeClickable(homeMainPage.Expanding_Globally_Europe);
			homeMainPage.expanding_Globally_Europe();
			Thread.sleep(3000);
			homeMainPage.expanding_Globally_Farword_Arrow_Button();
			homeMainPage.expanding_Globally_Backword_Arrow_Button();
			Thread.sleep(3000);
		}
	
		@Test(description=".",priority=20)
		@Feature("")
		@Description(".")
		public void Expanding_Globally_Nepal() throws InterruptedException
		{
			waitForElementToBeVisible(homeMainPage.Expanding_Globally_Nepal);
			waitForElementToBeClickable(homeMainPage.Expanding_Globally_Nepal);
			homeMainPage.expanding_Globally_Nepal();
			Thread.sleep(3000);
		}
	
		@Test(description=".",priority=21)
		@Feature("")
		@Description(".")
		public void View_All() throws InterruptedException
		{
			waitForElementToBeVisible(homeMainPage.View_All);
			waitForElementToBeClickable(homeMainPage.View_All);
			homeMainPage.view_All();
			Thread.sleep(3000);
			navigateback();
		}
	
			@Test(description=".",priority=22)
			@Feature("")
			@Description(".")
			public void Choose_Your_Ride() throws InterruptedException
			{
				waitForElementToBeVisible(homeMainPage.Choose_Your_Ride);
				waitForElementToBeClickable(homeMainPage.Choose_Your_Ride);
				homeMainPage.choose_Your_Ride();
				Thread.sleep(3000);	
				navigateback();
			}
			@Test(description=".",priority=23)
			@Feature("")
			@Description(".")
			public void Discover_Squadron() throws InterruptedException
			{
				waitForElementToBeVisible(homeMainPage.Discover_Squadron);
				waitForElementToBeClickable(homeMainPage.Discover_Squadron);
				homeMainPage.discover_Squadron();
				Thread.sleep(3000);	
				navigateback();
			}
		
			@Test(description=".",priority=24)
			@Feature("")
			@Description(".")
			public void Shop_Airspace() throws InterruptedException
			{
				waitForElementToBeVisible(homeMainPage.Shop_Airspace);
				waitForElementToBeClickable(homeMainPage.Shop_Airspace);
				homeMainPage.shop_Airspace();
				Thread.sleep(3000);	
				navigateback();
			}

}
