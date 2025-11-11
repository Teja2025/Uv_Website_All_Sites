package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class FaqsPage extends basePage{
	//Constructor
	public FaqsPage(WebDriver driver)
	{
		super(driver);
	}

	// Locators 

	//VIHICLES*
	
	//F77 MACH2
	
	public @FindBy(xpath="(//h3[text()='F77 Mach 2'])[1]")
	WebElement F77_Mach2;

	public @FindBy(xpath="(//a[text()='here'])[1]")
	WebElement F77_Mach2_Specsheet;

	public @FindBy(xpath="(//a[text()='080-694-53322'])[1]")
	WebElement F77_Mach2_Contact;

	public @FindBy(xpath="//a[text()='info@ultraviolette.com']")
	WebElement F77_Mach2_Email;

	public @FindBy(xpath="//a[text()='Configure']")
	WebElement F77_Mach2_Configure;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[2]/div[2]/div[2]/div[1]/div[4]/div/div[2]/p/a")
	WebElement F77_Mach2_Smarttech;

	public @FindBy(xpath="(//a[text()='here'])[3]")
	WebElement F77_Mach2_Configure2;
	
	//F77 SUPERSTREET
	
	public @FindBy(xpath="(//h3[text()='F77 SuperStreet'])[1]")
	WebElement F77_Superstreet;
	
	public @FindBy(xpath="//a[text()='Configure']")
	WebElement F77_Superstreet_Configure;
	
	//STREET TALK
	
	public @FindBy(xpath="(//h3[text()='Street Talk'])[1]")
	WebElement Street_Talk;

	//PRODUCT*
	
	//GENERAL
	
	public @FindBy(xpath="//h1[text()='Product']")
	WebElement Product;
	
	public @FindBy(xpath="(//a[text()='here'])[1]")
	WebElement General_Terms_And_Condition;
	
	public @FindBy(xpath="(//a[text()='here'])[2]")
	WebElement General_Squadron;
	
	public @FindBy(xpath="//a[text()='Pilot Talks Episode 01']")
	WebElement General_Youtube_Video1;
	
	public @FindBy(xpath="//a[text()='Pilot Talks Episode 02']")
	WebElement General_Youtube_Video2;
	
	//BATTERY
	
	public @FindBy(xpath="(//h3[text()='Battery'])[1]")
	WebElement Battery;
	
	//RANGE
	
	public @FindBy(xpath="(//h3[text()='Range'])[1]")
	WebElement Range;
	
	//CHARGING
	
	public @FindBy(xpath="(//h3[text()='Charging'])[1]")
	WebElement Charging;
	
	//WARRANTY
	
	public @FindBy(xpath="(//h3[text()='Warranty'])[1]")
	WebElement Warranty;
	
	public @FindBy(xpath="(//a[text()='here'])[1]")
	WebElement Warranty_Terms_And_Conditions;
	
	//SALES //h1[text()='Sales']
	
	public @FindBy(xpath="//h1[text()='Sales']")
	WebElement Sales;
	
	public @FindBy(xpath="//a[text()='link']")
	WebElement Testride_Testride;
	
	public @FindBy(xpath="(//h3[text()='Booking'])[1]")
	WebElement Booking;
	
	public @FindBy(xpath="(//h3[text()='Finance'])[1]")
	WebElement Finance;
	
	public @FindBy(xpath="(//a[text()='080-694-53322'])[1]")
	WebElement Finance_Contact_Number;
	
	public @FindBy(xpath="//a[text()='info@ultraviolette.com']")
	WebElement Finance_Email;
	
	public @FindBy(xpath="(//h3[text()='Purchase'])[1]")
	WebElement Purchase;
	
	public @FindBy(xpath="(//h3[text()='Accessories'])[1]")
	WebElement Accessories;
	
	//SERVICE
	
	public @FindBy(xpath="(//h1[text()='Service'])[1]")
	WebElement Service;
	
	public @FindBy(xpath="(//h3[text()='Service Frequency'])[1]")
	WebElement Service_Frequency;
	
	public @FindBy(xpath="(//h3[text()='Free Service'])[1]")
	WebElement Free_Service;
	
	public @FindBy(xpath="(//h3[text()='Service Scheduling'])[1]")
	WebElement Service_Scheduling;
	
	public @FindBy(xpath="(//a[text()='080-694-53322'])[1]")
	WebElement Service_Scheduling_Contact_Number;
	
	public @FindBy(xpath="//a[text()='support@ultraviolette.com']")
	WebElement Service_Scheduling_Email;
	
	public @FindBy(xpath="(//h3[text()='RSA'])[1]")
	WebElement Rsa;
	
	public @FindBy(xpath="(//h3[text()='Home Maintenance'])[1]")
	WebElement Home_Maintenance;
	
	//PUBLIC CHARGING*
	//SUPERNOVA
	
	public @FindBy(xpath="(//h1[text()='Public Charging'])[1]")
	WebElement Public_Charging;
	
	public @FindBy(xpath="(//a[text()='080-694-53322'])[1]")
	WebElement Customer_Care_Number;
	
	public @FindBy(xpath="(//a[text()='080-694-53322'])[2]")
	WebElement Toll_Free_Number1;
	
	public @FindBy(xpath="(//a[text()='support@ultraviolette.com'])")
	WebElement Supernova_Email;
	
	public @FindBy(xpath="(//a[text()='080-694-53322'])[3]")
	WebElement Toll_Free_Number2;
	
	
	
	
	// Action Methods 
	
	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette FAQs | Answers to Common Questions"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void f77_Mach2_Specsheet() {
		F77_Mach2_Specsheet.click();
	}

	public void  f77_Mach2_Contact() {
		 F77_Mach2_Contact.click();
	}

	public void f77_Mach2_Email() {
		F77_Mach2_Email.click();
	}

	public void f77_Mach2_Configure() {
		F77_Mach2_Configure.click();
	}

	public void F77_Mach2_Smarttech() {
		F77_Mach2_Smarttech.click();
	}

	public void f77_Mach2_Configure2() {
		F77_Mach2_Configure2.click();
	}
	
	public void  f77_Superstreet() {
		F77_Superstreet.click();
	}
	
	public void  f77_Superstreet_Configure() {
		F77_Superstreet_Configure.click();
	}

	public void street_Talk() {
		Street_Talk.click();
	}
	
	public void product() {
		Product.click();
	}
	
	public void general_Terms_And_Condition() {
		General_Terms_And_Condition.click();
	}
	
	public void general_Squadron() {
		General_Squadron.click();
	}
	
	public void general_Youtube_Video1() {
		General_Youtube_Video1.click();
	}
	
	public void general_Youtube_Video2() {
		General_Youtube_Video2.click();
	}
	
	public void battery() {
		Battery.click();
	}
	
	public void range() {
		Range.click();
	}
	
	public void charging() {
		Charging.click();
	}
	
	public void warranty() {
		Warranty.click();
	}
	
	public void warranty_Terms_And_Conditions() {
		Warranty_Terms_And_Conditions.click();
	}
	
	public void sales() {
		Sales.click();
	}
	
	public void  testride_Testride() {
		 Testride_Testride.click();
	}
	
	public void booking() {
		Booking.click();
	}
	
	public void finance() {
		Finance.click();
	}
	
	public void finance_Contact_Number() {
		Finance_Contact_Number.click();
	}
	
	public void finance_Email() {
		Finance_Email.click();
	}
	
	public void purchase() {
		Purchase.click();
	}
	
	public void accessories() {
		Accessories.click();
	}
	
	public void service() {
		Service.click();
	}
	
	public void service_Frequency() {
		Service_Frequency.click();
	}
	
	public void free_Service() {
		Free_Service.click();
	}
	
	public void service_Scheduling() {
		Service_Scheduling.click();
	}
	
	public void service_Scheduling_Contact_Number() {
		Service_Scheduling_Contact_Number.click();
	}
	
	public void service_Scheduling_Email() {
		Service_Scheduling_Email.click();
	}
	
	public void rsa() {
		Rsa.click();
	}
	
	public void home_Maintenance() {
		Home_Maintenance.click();
	}

	public void public_Charging() {
		Public_Charging.click();
	}
	
	public void  customer_Care_Number() {
		 Customer_Care_Number.click();
	}
	
	public void toll_Free_Number1() {
		Toll_Free_Number1.click();
	}
	
	public void supernova_Email() {
		Supernova_Email.click();
	}
	
	public void toll_Free_Number2() {
		Toll_Free_Number2.click();
	}


}


