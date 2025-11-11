package PageObjects;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class BookTestRidePage extends basePage{


	//constructor
	public BookTestRidePage(WebDriver driver)
	{
		super(driver);
	}

	//locators

	public @FindBy(id="dropdown_filed")
	WebElement Choose_Motorcycle;

	public	@FindBy(id="enteredFirstName")
	WebElement Enter_Name;

	public	@FindBy(id="phone-text")
	WebElement Mobile_Number;

	public	@FindBy(id="enteredEmailId")
	WebElement Enter_Email;

	public	@FindBy(xpath="(//div[@id='dropdown_filed'])[2]")
	WebElement Space_Station;

	public	@FindBy(id="enteredPIN")
	WebElement Enter_Pincode;

	public	@FindBy(xpath="(//div[text()='BOOK'])[3]")
	WebElement Book_Button;

	public	@FindBy(xpath="//div[text()='YOUR TEST RIDE IS BOOKED.']")
	WebElement msgHeading;


	//Action methods

	public void choose_Motorcycle() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Choose_Motorcycle).click().sendKeys("F77 SUPERSTREET").sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(3000);

	}

	public void enter_Name(String name)
	{
		Enter_Name.sendKeys(name);
	}

	public void mobile_Number(String number)
	{
		Mobile_Number.sendKeys(number);
	}
	public void enter_Email(String mail)
	{
		Enter_Email.sendKeys(mail);
	}

	public void space_Station() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Space_Station).click().sendKeys("BENGALURU").sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(3000);
	}

	public void enter_Pincode(String pincode)
	{
		Enter_Pincode.sendKeys(pincode);
	}

	public void book_Button()
	{
		Book_Button.click();
	}

	public boolean testRideBooked()
	{
		try {
			return(msgHeading.isDisplayed());
		}
		catch(Exception e) {
			return false;
		}
	}
}
