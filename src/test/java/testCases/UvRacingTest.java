package testCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.UvRacingPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class UvRacingTest extends baseClass {
	UvRacingPage uvRacingPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/f99");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		uvRacingPage=new UvRacingPage(driver); 
	} 

	@Test(description="",priority = 0)
	@Feature("PageTitle")
	@Description("")
	public void Landing_Page_Play_Video_Button() throws InterruptedException
	{
		uvRacingPage.landing_Page_Play_Video_Button();
		waitForElementToBeClickable(uvRacingPage.Landing_Page_Play_Video_Button);
		Thread.sleep(3000);

	}

	@Test(description="",priority = 1)
	@Feature("PageTitle")
	@Description("")
	public void Landing_Page_Video_Close_Button() throws InterruptedException
	{
		waitForElementToBeClickable(uvRacingPage.Landing_Page_Video_Close_Button);
		uvRacingPage.landing_Page_Video_Close_Button();
		//waitForElementToBeClickable(uvRacingPage.Landing_Page_Video_Close_Button);
		//Thread.sleep(3000);
	}

	@Test(description="",priority = 2)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling1() throws InterruptedException
	{
		scrollToElement(uvRacingPage.Image_1st);
		Thread.sleep(3000);

	}
	@Test(description="",priority = 3)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling2() throws InterruptedException
	{
		scrollToElement(uvRacingPage.Images_2nd);
		Thread.sleep(3000);
	}


	@Test(description="",priority = 4)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling3() throws InterruptedException
	{
		scrollToElement(uvRacingPage.F99_Values);
		Thread.sleep(3000);
	}


	@Test(description="",priority = 5)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling4() throws InterruptedException
	{

		scrollToElement(uvRacingPage.Image_4th);
		Thread.sleep(3000);
	}

	@Test(description="",priority = 6)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling5() throws InterruptedException
	{

		scrollToElement(uvRacingPage.F99_Track_Spec);
		Thread.sleep(3000);
	}

	@Test(description="",priority = 7)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling6() throws InterruptedException
	{

		scrollToElement(uvRacingPage.The_Apex_Predator);
		Thread.sleep(3000);

	}

	@Test(description="",priority = 8)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling7() throws InterruptedException
	{

		scrollToElement(uvRacingPage.Active_Aerodynamics);
		Thread.sleep(3000);

	}

	@Test(description="",priority = 9)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling8() throws InterruptedException
	{

		scrollToElement(uvRacingPage.Sortie_Never_Ends);
		Thread.sleep(3000);


	}

	@Test(description="",priority = 10)
	@Feature("PageTitle")
	@Description("")
	public void Iam_Interested_Button() throws InterruptedException
	{
		uvRacingPage.iam_Interested_Button();
		Thread.sleep(3000);
		navigateback();
	}

}
