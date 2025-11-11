package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class FooterLinks extends basePage{

	//Constructor

	public FooterLinks(WebDriver driver)
	{
		super(driver);
	}

	//Locators

	//*********Vehicles************

	public @FindBy(xpath="//a[text()='F77 Mach 2']")
	WebElement F77_Mach2;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[1]/div[1]/div[1]/div")
	WebElement F77_Mach2_Book;

	public @FindBy(xpath="//a[text()='F77 SuperStreet']")
	WebElement F77_Superstreet;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[1]/div[1]/div[2]/div/img")
	WebElement F77_Superstreet_Book;

	public @FindBy(xpath="//a[text()='Tesseract']")
	WebElement Tesseract;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[1]/div[1]/div[3]/div")
	WebElement Tesseract_Book;

	public @FindBy(xpath="//a[text()='Shockwave']")
	WebElement Shockwave;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[1]/div[1]/div[4]/div")
	WebElement Shockwave_Book;
	
	public @FindBy(xpath="//a[text()='UV Racing platform']")
	WebElement Uv_Racing_Platform;

	public @FindBy(xpath="(//a[text()='Limited Edition'])[2]")
	WebElement Limited_Edition;

	//***********Purchase*************

	public @FindBy(xpath="//a[text()='Book Online']")
	WebElement Book_Online;

	public @FindBy(xpath="//a[text()='Test ride']")
	WebElement Testride;

	public @FindBy(xpath="//a[text()='Potential Fuel Savings']")
	WebElement Potential_Fuel_Savings;

	public @FindBy(xpath="//a[text()='UV Squadron']")
	WebElement Uv_Squadron;

	public @FindBy(xpath="//span[text()='Rollout Calendar']")
	WebElement Rollout_Calendar;
	
	public @FindBy(xpath="")
	WebElement Locate_Us_Here;
	
	public @FindBy(xpath="(")
	WebElement Rollout_Calendar_Close_Button;

	public @FindBy(xpath="//a[text()='FAQ’s']")
	WebElement Faqs;

	public @FindBy(xpath="(//span[text()='Owner’s Manual'])[1]")
	WebElement Owners_Manual;
	
	public @FindBy(xpath="//p[text()='Download Full Specifications']")
	WebElement Download_Spec_Sheet;

	public @FindBy(xpath="//*[@id=\"spec-popup\"]/div[2]/div[1]/img")
	WebElement F77_Superstreet_Popup_Arrow;

	public @FindBy(xpath="//*[@id=\"spec-popup\"]/div[2]/div[2]/img")
	WebElement F77_Mach2_Popup_Arrow;

	public @FindBy(xpath="//*[@id=\"spec-popup\"]/div[1]/img[2]")
	WebElement Spec_Sheet_Popup_Close_Button;

	//*********Shop****************

	public @FindBy(xpath="(//a[text()='UV Airspace'])[1]")
	WebElement Uv_Airspace;
	
	public @FindBy(xpath="(//a[text()='F99 Collectible'])[1]")
	WebElement F99_Collectible;

	public @FindBy(xpath="(//a[text()='UV Lync'])[1]")
	WebElement Uv_Lync;

	public @FindBy(xpath="(//a[text()='Accessories'])[1]")
	WebElement Accessories;

	//**********Discover_Uv*********

	public @FindBy(xpath="(//a[text()='About Us'])[2]")
	WebElement About_Us;

	public @FindBy(xpath="//a[text()='In The News']")
	WebElement In_The_News;

	public @FindBy(xpath="(//a[text()='Careers'])[2]")
	WebElement Careers;

	public @FindBy(xpath="//a[text()='UV Smart Tech']")
	WebElement Uv_Smart_Tech;

	//**********Reach_Out***********

	public @FindBy(xpath="//a[text()='Locate A Spacestation']")
	WebElement Locate_A_Spacestation;

	public @FindBy(xpath="(//a[text()='Contact'])[1]")
	WebElement Contact;

	public @FindBy(xpath="(//a[text()='Grievance'])[1]")
	WebElement Grievance;

	public @FindBy(xpath="//a[text()='Enquiry']")
	WebElement Enquiry;

	public @FindBy(xpath="//a[text()='Retail Partnership']")
	WebElement Retail_Partnership;

	//**********Legal*************

	public @FindBy(xpath="//a[text()='Privacy Policy']")
	WebElement Privacy_Policy;

	public @FindBy(xpath="//a[text()='Terms Of Use']")
	WebElement Terms_Of_Use;

	public @FindBy(xpath="//a[text()='Sales T&C']")
	WebElement Sales_TC;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[1]/div[6]/div[4]/a")
	WebElement Booking_Agreement;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[1]/div[6]/div[5]/a")
	WebElement Pre_Booking_TC;

	//*******Future_Takes_Off_With_Us********

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[2]/div[1]/div[2]/div[2]/a[1]/img")
	WebElement Instagram;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[2]/div[1]/div[2]/div[2]/a[2]/img")
	WebElement You_Tube;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[2]/div[1]/div[2]/div[2]/a[3]/img")
	WebElement Linked_In;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[2]/div[1]/div[2]/div[2]/a[4]/img")
	WebElement Twitter;

	public @FindBy(xpath="(//a[text()='080-694-53322'])[2]")
	WebElement Contact_Number;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/footer/div/div[2]/div/div[2]/div[2]/div[2]/a/img")
	WebElement Watsapp;


	//*********Action_Methods*********Vehicles**********
	
	public void f77_Mach2()
	{
		F77_Mach2.click();
	}

	public void  f77_Mach2_Book()
	{
		 F77_Mach2_Book.click();
	}

	public void f77_Superstreet()
	{
		F77_Superstreet.click();
	}

	public void f77_Superstreet_Book()
	{
		F77_Superstreet_Book.click();
}
	
	public void tesseract_Book()
	{
		Tesseract_Book.click();
	}
	
	public void tesseract()
	{
		Tesseract.click();
	}
	

	public void shockwave()
	{
		Shockwave.click();
	}
	
	public void shockwave_Book()
	{
		 Shockwave_Book.click();
	}
	
	public void uv_Racing_Platform()
	{
		Uv_Racing_Platform.click();
	}
	
	public void limited_Edition()
	{
		Limited_Edition.click();
	}
	
	

	//*********Action_Methods*********Purchase**********
	
	public void book_Online()
	{
		Book_Online.click();
	}
	
	public void testride()
	{
		Testride.click();
	}
	
	public void potential_Fuel_Savings()
	{
		Potential_Fuel_Savings.click();
	}
	
	public void uv_Squadron()
	{
		Uv_Squadron.click();
	}
	
	public void rollout_Calendar()
	{
		Rollout_Calendar.click();
	}
	
	public void rollout_Calendar_Close_Button()
	{
		Rollout_Calendar_Close_Button.click();
	}
	
	public void locate_Us_Here()
	{
		Locate_Us_Here.click();
	}
	
	public void faqs()
	{
		Faqs.click();
	}
	
	public void owners_Manual()
	{
		Owners_Manual.click();
	}
	
	public void  downloadSpecSheet()
	{
		Download_Spec_Sheet.click();	
	}

	public void f77SuperstreetPopupArrow()
	{
		F77_Superstreet_Popup_Arrow.click();	
	}

	public void f77Mach2PopupArrow()
	{
		F77_Mach2_Popup_Arrow.click();	
	}

	public void specSheetPopupCloseButton()
	{
		Spec_Sheet_Popup_Close_Button.click();	
	}
	
	
	
	//*********Action_Methods*********shop**********
	
	public void uv_Airspace()
	{
		Uv_Airspace.click();
	}
	
	public void f99_Collectible()
	{
		F99_Collectible.click();
	}
	
	public void uv_Lync()
	{
		Uv_Lync.click();
	}
	
	public void accessories()
	{
		Accessories.click();
	}
	
	//*********Action_Methods*********Discover Uv**********

	
	public void about_Us() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(About_Us).click().build().perform();
		Thread.sleep(3000);
		
	}
	
	public void in_The_News()
	{
		In_The_News.click();
	}
	
	public void careers()
	{
		Careers.click();
	}
	
	public void uv_Smart_Tech() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Uv_Smart_Tech).click().build().perform();
		Thread.sleep(3000);
		
	}
	
	//*************Action_Methods**********Reach Out**********
	
	public void locate_A_Spacestation()
	{
		Locate_A_Spacestation.click();
	}
	

	public void contact()
	{
		Contact.click();
	}
	
	public void grievance()
	{
		Grievance.click();
	}
	
	public void enquiry() 
	{
		Enquiry.click();
	}
	
	public void retail_Partnership()
	{
		Retail_Partnership.click();
	}
	
	
	//*************Action_Methods**********Legal**********
	
	public void privacy_Policy()
	{
		Privacy_Policy.click();
	}

	public void terms_Of_Use()
	{
		Terms_Of_Use.click();
	}

	public void sales_TC()
	{
		Sales_TC.click();
	}

	public void booking_Agreement()
	{
		Booking_Agreement.click();
	}
	
	public void  pre_Booking_TC()
	{
		 Pre_Booking_TC.click();
	}

	//*******Action_Methods************Future_Takes_Off_With_Us********
	
	public void  instagram()
	{
		Instagram.click();
	}

	public void  you_Tube()
	{
		You_Tube.click();
	}
	
	public void linked_In()
	{
		 Linked_In.click();
	}

	public void twitter()
	{
		Twitter.click();
	}
	
	public void contact_Number()
	{
		Contact_Number.click();
	}

	public void watsapp()
	{
		Watsapp.click();
	}
}
