package testCases;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObjects.CareersPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class CareersTest extends baseClass{

	CareersPage careersPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/careers");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		careersPage=new CareersPage(driver);
	}


	@Test(description=".",priority = 0)
	@Feature("")
	@Description("")
	public void Work_With_Us_Button() throws InterruptedException
	{
		careersPage.work_With_Us_Button();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(2000,0)");
		Thread.sleep(1000);
	}

	@Test(description=".",priority = 1)
	@Feature("")
	@Description("")
	public void Step_Into_The_Future_Video_Button() throws InterruptedException
	{	
		waitForElementToBeVisible(careersPage.Step_Into_The_Future_Video_Button);
		waitForElementToBeClickable(careersPage.Step_Into_The_Future_Video_Button);
		careersPage.step_Into_The_Future_Video_Button();
	}

	@Test(description=".",priority = 2)
	@Feature("")
	@Description("")
	public void First_Image_Arrow_Buttons() throws InterruptedException
	{
		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(careersPage.First_Image_Farword_Arrow);
			waitForElementToBeClickable(careersPage.First_Image_Farword_Arrow);
			careersPage.first_Image_Farword_Arrow();
			Thread.sleep(2000);
		}

		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(careersPage.First_Image_Backword_Arrow);
			waitForElementToBeClickable(careersPage.First_Image_Backword_Arrow);
			careersPage.first_Image_Backword_Arrow();
			Thread.sleep(2000);
		}
	}

	@Test(description=".",priority = 3)
	@Feature("")
	@Description("")
	public void Second_Image_Arrow_Buttons() throws InterruptedException
	{
		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(careersPage.Second_Image_Backword_Arrow);
			waitForElementToBeClickable(careersPage.Second_Image_Backword_Arrow);
			careersPage.second_Image_Backword_Arrow();
			Thread.sleep(2000);
		}

		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(careersPage.Second_Image_Farword_Arrow);
			waitForElementToBeClickable(careersPage.Second_Image_Farword_Arrow);
			careersPage.second_Image_Farword_Arrow();
			Thread.sleep(2000);
		}
	}

	@Test(description=".",priority = 4)
	@Feature("")
	@Description("")
	public void Search_Field() throws InterruptedException
	{	
		waitForElementToBeVisible(careersPage.Search_Field);
		waitForElementToBeClickable(careersPage.Search_Field);
		careersPage.Search_Field.sendKeys("Lead");
		Thread.sleep(2000);
		careersPage.Search_Field.sendKeys(Keys.chord(Keys.CONTROL,"a"));
		careersPage.Search_Field.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(2000);
		careersPage.Search_Field.sendKeys("hgvdxhgvcj");
		Thread.sleep(2000);
		careersPage.Search_Field.clear();
		Thread.sleep(2000);
		careersPage.Search_Field.sendKeys("Lead");
		Thread.sleep(2000);	
	}

	@Test(description=".",priority = 5)
	@Feature("")
	@Description("")
	public void Lead() throws InterruptedException
	{	
		waitForElementToBeVisible(careersPage.Lead);
		waitForElementToBeClickable(careersPage.Lead);
		careersPage.lead();
	}

}
