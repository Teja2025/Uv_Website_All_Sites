package testCases;

import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.EnquiryPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class EnquiryTest extends baseClass{
	EnquiryPage enquiryPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/enquiry");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		enquiryPage=new EnquiryPage(driver); 
	} 


	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void Select_One() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Select_One);
		enquiryPage.select_One();

	}

	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Select_Your_Query() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Select_Your_Query);
		enquiryPage.select_Your_Query();
		Thread.sleep(3000);

	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Enter_Name);
		enquiryPage.enter_Name("Testing56576");
		Thread.sleep(3000);
		enquiryPage.Enter_Name.clear();
		Thread.sleep(3000);
		enquiryPage.enter_Name("Testing");
	}

	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void country() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Country);
		enquiryPage.country();
		Thread.sleep(3000);

	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void State() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.State);
		enquiryPage.state();
		Thread.sleep(3000);

	}

	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Enter_Postal_Code() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Enter_Postal_Code);
		enquiryPage.enter_Postal_Code("5656t");
		Thread.sleep(3000);
		enquiryPage.Enter_Postal_Code.clear();
		Thread.sleep(3000);
		enquiryPage.enter_Postal_Code("565656");

	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Enter_Phone_Number() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Enter_Phone_Number);
		enquiryPage.enter_Phone_Number("5656t56776");
		Thread.sleep(3000);
		enquiryPage.Enter_Phone_Number.clear();
		Thread.sleep(3000);
		enquiryPage.enter_Phone_Number("8152946392");

	}

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void Enter_Email_Id() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Enter_Email_Id);
		enquiryPage.enter_Email_Id("fdryfc.com");
		Thread.sleep(3000);
		enquiryPage.Enter_Email_Id.clear();
		Thread.sleep(3000);
		enquiryPage.enter_Email_Id("tejashwini.c@ultraviolette.com");

	}

	@Test(description="",priority = 8)
	@Feature("")
	@Description("")
	public void Subscribe_CheckBox() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Subscribe_CheckBox);
		enquiryPage.subscribe_CheckBox();

	}

	@Test(description="",priority = 9)
	@Feature("")
	@Description("")
	public void next_Button() throws InterruptedException
	{
		waitForElementToBeClickable(enquiryPage.Next_Button);
		enquiryPage.next_Button();

	}

}
