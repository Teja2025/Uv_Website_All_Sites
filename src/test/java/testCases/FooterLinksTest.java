package testCases;
import java.awt.AWTException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.FooterLinks;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
@Epic("Footer_links")

public class FooterLinksTest  extends baseClass
{
	FooterLinks footerLinks;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		footerLinks=new FooterLinks(driver); 
	}  

	//************VEHICLES***************

	@Test(description="Verify that the F77 Mach2 footer link is visible, clickable, and directs the user correctly to the F77 Mach2 page.",priority = 0)
	@Feature("F77_Mach2")
	@Description("Verify that the F77 Mach2 footer link is visible, clickable, and directs the user correctly to the F77 Mach2 page.")
	public void F77_Mach2() throws InterruptedException
	{
		scrollToElement(footerLinks.F77_Mach2);
		waitForElementToBeVisible(footerLinks.F77_Mach2);
		waitForElementToBeClickable(footerLinks.F77_Mach2);
		footerLinks.f77_Mach2();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the F77 Mach2 Book Button is visible, clickable, and directs the user correctly to the F77 Mach2 Configure page",priority = 1)
	@Feature("")
	@Description("Verify that the F77 Mach2 Book Button is visible, clickable, and directs the user correctly to the F77 Mach2 Configure page.")
	public void F77_Mach2_Book() throws InterruptedException
	{
		scrollToElement(footerLinks.F77_Mach2_Book);
		waitForElementToBeVisible(footerLinks.F77_Mach2_Book);
		waitForElementToBeClickable(footerLinks.F77_Mach2_Book);
		footerLinks.f77_Mach2_Book();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}


	@Test(description="Verify that the F77 Superstreet footer link is visible, clickable, and directs the user correctly to the F77 Superstreet page.",priority = 2)
	@Feature("")
	@Description("Verify that the F77 Superstreet footer link is visible, clickable, and directs the user correctly to the F77 Superstreet page.")
	public void F77_Superstreet() throws InterruptedException
	{
		scrollToElement(footerLinks.F77_Superstreet);
		waitForElementToBeVisible(footerLinks.F77_Superstreet);
		waitForElementToBeClickable(footerLinks.F77_Superstreet);
		footerLinks.f77_Superstreet();	
		Thread.sleep(3000);
	}

	@Test(description="Verify that the F77_Superstreet_Book Button is visible, clickable, and directs the user correctly to the F77_Superstreet Configure page.",priority = 3)
	@Feature("")
	@Description("Verify that the F77_Superstreet_Book Button is visible, clickable, and directs the user correctly to the F77_Superstreet Configure page")
	public void F77_Superstreet_Book() throws InterruptedException
	{
		scrollToElement(footerLinks.F77_Superstreet_Book);
		waitForElementToBeVisible(footerLinks.F77_Superstreet_Book);
		waitForElementToBeClickable(footerLinks.F77_Superstreet_Book);
		footerLinks.f77_Superstreet_Book();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Tesseract footer link is visible, clickable, and directs the user correctly to the Tesseract page.",priority = 4)
	@Feature("")
	@Description("Verify that the Tesseract footer link is visible, clickable, and directs the user correctly to the Tesseract page.")
	public void Tesseract() throws InterruptedException
	{
		scrollToElement(footerLinks.Tesseract);
		waitForElementToBeVisible(footerLinks.Tesseract);
		waitForElementToBeClickable(footerLinks.Tesseract);
		footerLinks.tesseract();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Tesseract_Book Button is visible, clickable, and directs the user correctly to the Tesseract Configure page",priority = 5)
	@Feature("")
	@Description("Verify that the Tesseract  Button is visible, clickable, and directs the user correctly to the Tesseract Configure page")
	public void Tesseract_Book() throws InterruptedException
	{
		scrollToElement(footerLinks.Tesseract_Book);
		waitForElementToBeVisible(footerLinks.Tesseract_Book);
		waitForElementToBeClickable(footerLinks.Tesseract_Book);
		footerLinks.tesseract_Book();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Shockwave footer link is visible, clickable, and directs the user correctly to the Shockwave page.",priority = 6)
	@Feature("")
	@Description("Verify that the Shockwave footer link is visible, clickable, and directs the user correctly to the Shockwave page.")
	public void Shockwave() throws InterruptedException
	{
		scrollToElement(footerLinks.Shockwave);
		waitForElementToBeVisible(footerLinks.Shockwave);
		waitForElementToBeClickable(footerLinks.Shockwave);
		footerLinks.shockwave();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Shockwave_Book Button is visible, clickable, and directs the user correctly to the Shockwave_Book Configure page",priority = 7)
	@Feature("")
	@Description("Verify that the Shockwave_Book Button is visible, clickable, and directs the user correctly to the Shockwave_Book Configure page")
	public void Shockwave_Book() throws InterruptedException
	{
		scrollToElement(footerLinks.Shockwave_Book);
		waitForElementToBeVisible(footerLinks.Shockwave_Book);
		waitForElementToBeClickable(footerLinks.Shockwave_Book);
		footerLinks.shockwave_Book();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Uv_Racing_Platform footer link is visible, clickable, and directs the user correctly to the F99 page.",priority = 8)
	@Feature("")
	@Description("Verify that the Uv_Racing_Platform footer link is visible, clickable, and directs the user correctly to the F99 page.")
	public void Uv_Racing_Platform() throws InterruptedException
	{
		scrollToElement(footerLinks.Uv_Racing_Platform);
		waitForElementToBeVisible(footerLinks.Uv_Racing_Platform);
		waitForElementToBeClickable(footerLinks.Uv_Racing_Platform);
		footerLinks.uv_Racing_Platform();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Limited_Edition footer link is visible, clickable, and directs the user correctly to the Limited_Edition page.",priority = 9)
	@Feature("")
	@Description("Verify that the Limited_Edition footer link is visible, clickable, and directs the user correctly to the Limited_Edition page.")
	public void Limited_Edition() throws InterruptedException
	{
		scrollToElement(footerLinks.Limited_Edition);
		waitForElementToBeVisible(footerLinks.Limited_Edition);
		waitForElementToBeClickable(footerLinks.Limited_Edition);
		footerLinks.limited_Edition();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	//****************PURCHASE*****************

	@Test(description="Verify that the Book_Online footer link is visible, clickable, and directs the user correctly to the configure page.",priority = 10)
	@Feature("")
	@Description("Verify that the Book_Online footer link is visible, clickable, and directs the user correctly to the configure page.")
	public void Book_Online() throws InterruptedException
	{
		scrollToElement(footerLinks.Book_Online);
		waitForElementToBeVisible(footerLinks.Book_Online);
		waitForElementToBeClickable(footerLinks.Book_Online);
		footerLinks.book_Online();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Testride footer link is visible, clickable, and directs the user correctly to the Testride page.",priority = 11)
	@Feature("")
	@Description("Verify that the Testride footer link is visible, clickable, and directs the user correctly to the Testride page.")
	public void Testride() throws InterruptedException
	{
		scrollToElement(footerLinks.Testride);
		waitForElementToBeVisible(footerLinks.Testride);
		waitForElementToBeClickable(footerLinks.Testride);
		footerLinks.testride();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Potential_Fuel_Savings footer link is visible, clickable, and directs the user correctly to the Configure page.",priority = 12)
	@Feature("")
	@Description("Verify that the Potential_Fuel_Savings footer link is visible, clickable, and directs the user correctly to the Configure page.")
	public void Potential_Fuel_Savings() throws InterruptedException
	{
		scrollToElement(footerLinks.Potential_Fuel_Savings);
		waitForElementToBeVisible(footerLinks.Potential_Fuel_Savings);
		waitForElementToBeClickable(footerLinks.Potential_Fuel_Savings);
		footerLinks.potential_Fuel_Savings();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Uv_Squadron footer link is visible, clickable, and directs the user correctly to the Uv_Squadron page.",priority = 11)
	@Feature("")
	@Description("Verify that the Uv_Squadron footer link is visible, clickable, and directs the user correctly to the Uv_Squadron page.")
	public void Uv_Squadron() throws InterruptedException
	{
		scrollToElement(footerLinks.Uv_Squadron);
		waitForElementToBeVisible(footerLinks.Uv_Squadron);
		waitForElementToBeClickable(footerLinks.Uv_Squadron);
		footerLinks.uv_Squadron();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	//	@Test(description="",priority = 0)
	//	@Feature("")
	//	@Description("")
	//	public void Rollout_Calendar() throws InterruptedException
	//	{
	//		scrollToElement(footerLinks.Rollout_Calendar);
	//		waitForElementToBeVisible(footerLinks.Rollout_Calendar);
	//		footerLinks.rollout_Calendar();	
	//
	//	}
	//
	//	@Test(description="",priority = 0)
	//	@Feature("")
	//	@Description("")
	//	public void Locate_Us_Here() throws InterruptedException
	//	{
	//
	//		waitForElementToBeClickable(footerLinks.Uv_Squadron);
	//		footerLinks.locate_Us_Here();	
	//		navigateback();
	//	}
	//
	//
	//	@Test(description="",priority = 0)
	//	@Feature("")
	//	@Description("")
	//	public void Rollout_Calendar_Close_Button() throws InterruptedException
	//	{
	//
	//		footerLinks.rollout_Calendar();	
	//		waitForElementToBeClickable(footerLinks.Uv_Squadron);
	//		footerLinks.rollout_Calendar_Close_Button();	
	//
	//	}

	@Test(description="Verify that the Faqs footer link is visible, clickable, and directs the user correctly to the Faqs page.",priority = 12)
	@Feature("")
	@Description("Verify that the Faqs footer link is visible, clickable, and directs the user correctly to the Faqs page.")
	public void Faqs() throws InterruptedException
	{
		scrollToElement(footerLinks.Faqs);
		waitForElementToBeVisible(footerLinks.Faqs);
		waitForElementToBeClickable(footerLinks.Faqs);
		footerLinks.faqs();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Owners_Manual footer link is visible, clickable, and Owners_Manual popup will opens.",priority = 13)
	@Feature("")
	@Description("Verify that the Owners_Manual footer link is visible, clickable, and Owners_Manual popup will opens.")
	public void Owners_Manual() throws InterruptedException
	{   

		scrollToElement(footerLinks.Owners_Manual);
		waitForElementToBeVisible(footerLinks.Owners_Manual);
		waitForElementToBeClickable(footerLinks.Owners_Manual);
		footerLinks.owners_Manual();
		Thread.sleep(3000);
		parentToSwitch(footerLinks.F77_Superstreet_Popup_Arrow);
		Thread.sleep(3000);
		parentToSwitch(footerLinks.F77_Mach2_Popup_Arrow);
		Thread.sleep(3000);
		footerLinks.specSheetPopupCloseButton();
		Thread.sleep(3000);
	}

	//*************SHOP************

	@Test(description="Verify that the Uv_Airspace footer link is visible, clickable, and directs the user correctly to the Uv_Airspace page.",priority = 14)
	@Feature("")
	@Description("Verify that the Uv_Airspace footer link is visible, clickable, and directs the user correctly to the Uv_Airspace page.")
	public void Uv_Airspace() throws InterruptedException
	{
		scrollToElement(footerLinks.Uv_Airspace);
		waitForElementToBeVisible(footerLinks.Uv_Airspace);
		waitForElementToBeClickable(footerLinks.Uv_Airspace);
		footerLinks.uv_Airspace();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);

	}

	@Test(description="Verify that the F99_Collectible footer link is visible, clickable, and directs the user correctly to the F99_Collectible page.",priority = 15)
	@Feature("")
	@Description("Verify that the F99_Collectible footer link is visible, clickable, and directs the user correctly to the F99_Collectible page.")
	public void F99_Collectible() throws InterruptedException
	{
		scrollToElement(footerLinks.F99_Collectible);
		waitForElementToBeVisible(footerLinks.F99_Collectible);
		waitForElementToBeClickable(footerLinks.F99_Collectible);
		parentToSwitch(footerLinks.F99_Collectible);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Uv_Lync footer link is visible, clickable, and directs the user correctly to the Uv_Lync page.",priority = 16)
	@Feature("")
	@Description("Verify that the Uv_Lync footer link is visible, clickable, and directs the user correctly to the Uv_Lync page.")
	public void Uv_Lync() throws InterruptedException
	{
		scrollToElement(footerLinks.Uv_Lync);
		waitForElementToBeVisible(footerLinks.Uv_Lync);
		waitForElementToBeClickable(footerLinks.Uv_Lync);
		footerLinks.uv_Lync();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Accessories footer link is visible, clickable, and directs the user correctly to the Accessories page.",priority = 17)
	@Feature("")
	@Description("Verify that the Accessories footer link is visible, clickable, and directs the user correctly to the Accessories page.")
	public void Accessories() throws InterruptedException
	{
		scrollToElement(footerLinks.Accessories);
		waitForElementToBeVisible(footerLinks.Accessories);
		waitForElementToBeClickable(footerLinks.Accessories);
		footerLinks.accessories();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}


	//*******************DISCOVER UV***************

	@Test(description="Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.",priority = 18)
	@Feature("")
	@Description("Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.")
	public void About_Us() throws InterruptedException
	{
		scrollToElement(footerLinks.About_Us);
		waitForElementToBeVisible(footerLinks.About_Us);
		waitForElementToBeClickable(footerLinks.About_Us);
		footerLinks.about_Us();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the In_The_News footer link is visible, clickable, and directs the user correctly to the Press page.",priority = 19)
	@Feature("")
	@Description("Verify that the In_The_News footer link is visible, clickable, and directs the user correctly to the Press page.")
	public void In_The_News() throws InterruptedException
	{
		scrollToElement(footerLinks.In_The_News);
		waitForElementToBeVisible(footerLinks.In_The_News);
		waitForElementToBeClickable(footerLinks.In_The_News);
		footerLinks.in_The_News();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Careers footer link is visible, clickable, and directs the user correctly to the Careers page.",priority = 20)
	@Feature("")
	@Description("Verify that the Careers footer link is visible, clickable, and directs the user correctly to the Careers page.")
	public void Careers() throws InterruptedException
	{
		scrollToElement(footerLinks.In_The_News);
		waitForElementToBeVisible(footerLinks.Careers);
		waitForElementToBeClickable(footerLinks.Careers);
		footerLinks.careers();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	//
	@Test(description="Verify that the Uv_Smart_Tech footer link is visible, clickable, and directs the user correctly to the Uv_Smart_Tech page.",priority = 21)
	@Feature("")
	@Description("Verify that the Uv_Smart_Tech footer link is visible, clickable, and directs the user correctly to the Uv_Smart_Tech page.")
	public void Uv_Smart_Tech() throws InterruptedException
	{

		scrollToElement(footerLinks.Uv_Smart_Tech);
		waitForElementToBeVisible(footerLinks.Uv_Smart_Tech);
		waitForElementToBeClickable(footerLinks.Uv_Smart_Tech);
		footerLinks.uv_Smart_Tech();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	//**************REACH OUT************

	@Test(description="Verify that the Locate_A_Spacestation footer link is visible, clickable, and directs the user correctly to the Location page.",priority = 22)
	@Feature("")
	@Description("Verify that the Locate_A_Spacestation footer link is visible, clickable, and directs the user correctly to the Location page.")
	public void Locate_A_Spacestation() throws InterruptedException
	{
		scrollToElement(footerLinks.Locate_A_Spacestation);
		waitForElementToBeVisible(footerLinks.Locate_A_Spacestation);
		waitForElementToBeClickable(footerLinks.Locate_A_Spacestation);
		footerLinks.locate_A_Spacestation();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Contact footer link is visible, clickable, and directs the user correctly to the Contact page.",priority = 23)
	@Feature("")
	@Description("Verify that the Contact footer link is visible, clickable, and directs the user correctly to the Contact page.")
	public void Contact() throws InterruptedException
	{
		scrollToElement(footerLinks.Contact);
		waitForElementToBeVisible(footerLinks.Contact);
		waitForElementToBeClickable(footerLinks.Contact);
		footerLinks.contact();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Grievance footer link is visible, clickable, and directs the user correctly to the Contact page.",priority = 24)
	@Feature("")
	@Description("Verify that the Grievance footer link is visible, clickable, and directs the user correctly to the Contact page.")
	public void Grievance() throws InterruptedException
	{
		scrollToElement(footerLinks.Grievance);
		waitForElementToBeVisible(footerLinks.Grievance);
		waitForElementToBeClickable(footerLinks.Grievance);
		footerLinks.grievance();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Enquiry footer link is visible, clickable, and directs the user correctly to the Enquiry page.",priority = 25)
	@Feature("")
	@Description("Verify that the Enquiry footer link is visible, clickable, and directs the user correctly to the Enquiry page.")
	public void Enquiry() throws InterruptedException
	{
		scrollToElement(footerLinks.Enquiry);
		waitForElementToBeVisible(footerLinks.Enquiry);
		waitForElementToBeClickable(footerLinks.Enquiry);
		footerLinks.enquiry();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.",priority = 26)
	@Feature("")
	@Description("Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.")
	public void Retail_Partnership() throws InterruptedException
	{
		scrollToElement(footerLinks.Retail_Partnership);
		waitForElementToBeVisible(footerLinks.Retail_Partnership);
		waitForElementToBeClickable(footerLinks.Retail_Partnership);
		footerLinks.retail_Partnership();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	//***********LEGAL*************

	@Test(description="Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.",priority = 27)
	@Feature("")
	@Description("Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.")
	public void Privacy_Policy() throws InterruptedException
	{
		scrollToElement(footerLinks.Privacy_Policy);
		waitForElementToBeVisible(footerLinks.Privacy_Policy);
		waitForElementToBeClickable(footerLinks.Privacy_Policy);
		parentToSwitch(	footerLinks.Privacy_Policy);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.",priority = 28)
	@Feature("")
	@Description("Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.")
	public void Terms_Of_Use() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Terms_Of_Use);
		waitForElementToBeClickable(footerLinks.Terms_Of_Use);
		parentToSwitch(	footerLinks.Terms_Of_Use);
		Thread.sleep(3000);
	}	

	@Test(description="Verify that the Sales_TC footer link is visible, clickable, and that the Sales_TC PDF loads properly.",priority = 29)
	@Feature("")
	@Description("Verify that the Sales_TC footer link is visible, clickable, and that the Sales_TC PDF loads properly.")
	public void Sales_TC() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Sales_TC);
		waitForElementToBeClickable(footerLinks.Sales_TC);
		parentToSwitch(	footerLinks.Sales_TC);
		Thread.sleep(3000);
	}


	@Test(description="Verify that the Booking_Agreement footer link is visible, clickable, and that the Booking_Agreement PDF loads properly.",priority = 30)
	@Feature("")
	@Description("Verify that the Booking_Agreement footer link is visible, clickable, and that the Booking_Agreement PDF loads properly.")
	public void Booking_Agreement() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Booking_Agreement);
		waitForElementToBeClickable(footerLinks.Booking_Agreement);
		parentToSwitch(	footerLinks.Booking_Agreement);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Pre_Booking_TC footer link is visible, clickable, and that the Pre_Booking_TC PDF loads properly.",priority = 31)
	@Feature("")
	@Description("Verify that the Pre_Booking_TC footer link is visible, clickable, and that the Pre_Booking_TC PDF loads properly.")
	public void Pre_Booking_TC() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Pre_Booking_TC);
		waitForElementToBeClickable(footerLinks.Pre_Booking_TC);
		parentToSwitch(	footerLinks.Pre_Booking_TC);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Instagram footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Instagram page.",priority = 32)
	@Feature("")
	@Description("Verify that the Instagram footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Instagram page.")
	public void  Instagram() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Instagram);
		waitForElementToBeClickable(footerLinks.Instagram);	
		parentToSwitch(	footerLinks.Instagram);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the You_Tube footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette You_Tube page.",priority = 33)
	@Feature("")
	@Description("Verify that the You_Tube footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette You_Tube page.")
	public void  You_Tube() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.You_Tube);
		waitForElementToBeClickable(footerLinks.You_Tube);	
		parentToSwitch(	footerLinks.You_Tube);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Linked_In footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Linked_In page.",priority = 34)
	@Feature("")
	@Description("Verify that the Linked_In footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Linked_In page.")
	public void  Linked_In() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Linked_In);
		waitForElementToBeClickable(footerLinks.Linked_In);	
		parentToSwitch(	footerLinks.Linked_In);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Twitter footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Twitter page.",priority = 35)
	@Feature("")
	@Description("Verify that the Twitter footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Twitter page.")
	public void Twitter() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Twitter);
		waitForElementToBeClickable(footerLinks.Twitter);		
		parentToSwitch(	footerLinks.Twitter);
		Thread.sleep(3000);
	}

	

	@Test(description="Verify that the Watsapp footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Watsapp page.",priority = 36)
	@Feature("")
	@Description("Verify that the Watsapp footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Watsapp page.")
	public void Watsapp() throws InterruptedException
	{
		waitForElementToBeVisible(footerLinks.Watsapp);
		waitForElementToBeClickable(footerLinks.Watsapp);	
		footerLinks.watsapp();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="Verify that the Contact_Number Text link is visible, clickable, and directs the user correctly to the Ultraviolette Contact page.",priority = 37)
	@Feature("")
	@Description("Verify that the Contact_Number Text link  is visible, clickable, and directs the user correctly to the Ultraviolette Contact page.")
	public void Contact_Number() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(footerLinks.Contact_Number);
		waitForElementToBeClickable(footerLinks.Contact_Number);	
		footerLinks.contact_Number();	
		robotclass();
		Thread.sleep(3000);
	}
}
