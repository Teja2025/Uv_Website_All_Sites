package Forms_Test;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import baseClasses.BaseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import utilities.DataProviders;


public class EnquiryForm extends BaseClass {
	
	EnquiryFormPage enquiryFormPage;

		@BeforeClass
		public void setup()
		{
			driver.get("https://www.ultraviolette.com/enquiry");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			enquiryFormPage=new EnquiryFormPage(driver); 
		} 


		@Test(description="",priority = 0,dataProvider = "EnquiryData", dataProviderClass = DataProviders.class, groups = "DataDriven")
		@Feature("")
		@Description("")
		public void Select_One(String name, String postalcode,String phonenumber,String email,String exp) throws InterruptedException
		{
			waitForElementToBeClickable(enquiryFormPage.Select_One);
			enquiryFormPage.select_One();
			waitForElementToBeClickable(enquiryFormPage.Select_Your_Query);
			enquiryFormPage.select_Your_Query();
			Thread.sleep(3000);
			waitForElementToBeClickable(enquiryFormPage.Enter_Name);
			enquiryFormPage.enter_Name(name);
		}

//		@Test(description="",priority = 3)
//		@Feature("")
//		@Description("")
//		public void country() throws InterruptedException
//		{
//			waitForElementToBeClickable(enquiryPage.Country);
//			enquiryPage.country();
//			Thread.sleep(3000);
//
//		}
//
//		@Test(description="",priority = 4)
//		@Feature("")
//		@Description("")
//		public void State() throws InterruptedException
//		{
//			waitForElementToBeClickable(enquiryPage.State);
//			enquiryPage.state();
//			Thread.sleep(3000);
//
//		}
//
//		@Test(description="",priority = 5)
//		@Feature("")
//		@Description("")
//		public void Enter_Postal_Code() throws InterruptedException
//		{
//			waitForElementToBeClickable(enquiryPage.Enter_Postal_Code);
//			enquiryPage.enter_Postal_Code("5656t");
//			Thread.sleep(3000);
//			enquiryPage.Enter_Postal_Code.clear();
//			Thread.sleep(3000);
//			enquiryPage.enter_Postal_Code("565656");
//
//		}
//
//		@Test(description="",priority = 6)
//		@Feature("")
//		@Description("")
//		public void Enter_Phone_Number() throws InterruptedException
//		{
//			waitForElementToBeClickable(enquiryPage.Enter_Phone_Number);
//			enquiryPage.enter_Phone_Number("5656t56776");
//			Thread.sleep(3000);
//			enquiryPage.Enter_Phone_Number.clear();
//			Thread.sleep(3000);
//			enquiryPage.enter_Phone_Number("8152946392");
//
//		}
//
//		@Test(description="",priority = 7)
//		@Feature("")
//		@Description("")
//		public void Enter_Email_Id() throws InterruptedException
//		{
//			waitForElementToBeClickable(enquiryPage.Enter_Email_Id);
//			enquiryPage.enter_Email_Id("fdryfc.com");
//			Thread.sleep(3000);
//			enquiryPage.Enter_Email_Id.clear();
//			Thread.sleep(3000);
//			enquiryPage.enter_Email_Id("tejashwini.c@ultraviolette.com");
//
//		}
//
//		@Test(description="",priority = 8)
//		@Feature("")
//		@Description("")
//		public void Subscribe_CheckBox() throws InterruptedException
//		{
//			waitForElementToBeClickable(enquiryPage.Subscribe_CheckBox);
//			enquiryPage.subscribe_CheckBox();
//
//		}
//
//		@Test(description="",priority = 9)
//		@Feature("")
//		@Description("")
//		public void next_Button() throws InterruptedException
//		{
//			waitForElementToBeClickable(enquiryPage.Next_Button);
//			enquiryPage.next_Button();
//
//		}

	}


