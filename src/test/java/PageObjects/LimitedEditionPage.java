package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class LimitedEditionPage extends basePage{
	
	//Constructor
	public LimitedEditionPage(WebDriver driver)
	{
		super(driver);	
	}
	
	//Locators
	public @FindBy(xpath="//div[text()='escape velocity attained']")
	WebElement Escape_Velocity_Attained;
	
	public @FindBy(xpath="//div[text()='10 space machines only.']")
	WebElement Space_Machines_Only;
	
	public @FindBy(xpath="//div[text()='Ultraviolette F77']")
	WebElement Ultraviolette_F77;
	
	public @FindBy(xpath="//a[text()='DOWNLOAD FULL SPECIFICATION']")
	WebElement Download_full_Specification;
	
	public @FindBy(id="phone-text")
	WebElement Space_Edition_Phone_Number;
	
	public @FindBy(xpath="//div[text()='Notify']")
	WebElement Notify_Button;
	
	
	
	//Action methods
	
	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette Limited Edition Electric Vehicles | Ultraviolette F77 Space Edition"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}
	
	public void space_Edition_Phone_Number(String mobilenumber) {
		Space_Edition_Phone_Number.sendKeys(mobilenumber);
	}
	
	public void notify_Button() {
		Notify_Button.click();
	}
	

}
