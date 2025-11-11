package PageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class F99enquiry extends basePage{

	public F99enquiry(WebDriver driver) {
		super(driver);
	}

	//locators
	public @FindBy(id="enteredFullName")
	WebElement Full_Name;

	public @FindBy(id="dropdown_filed")
	WebElement Country;

	public @FindBy(xpath="//div[text()='INDIA']")
	WebElement India;

	public	@FindBy(id="phone-text")
	WebElement Mobile_Number;

	public	@FindBy(id="enteredEmailId")
	WebElement Email;

	public	@FindBy(xpath="//div[text()='NEXT']")
	WebElement Next;

	//Action methods

	public void full_Name(String name)
	{
		Full_Name.sendKeys(name);
	}

	public void country() throws InterruptedException
	{
		Actions action = new Actions(driver);
		action.moveToElement(Country).click().sendKeys("INDIA").build().perform();
		India.click(); 
	}

	public void mobile_Number(String mobilenumber)
	{
		Mobile_Number.sendKeys(mobilenumber);
	}

	public void email(String email)
	{
		Email.sendKeys(email);
	}
	public void next()
	{
		Next.click();
	}

}
