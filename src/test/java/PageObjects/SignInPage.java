package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class SignInPage extends basePage{

	//Constructor

	public SignInPage(WebDriver driver)
	{
		super(driver);
	}

	//Locater
	
	public @FindBy(xpath="//input[@placeholder='ENTER EMAIL']")
	WebElement Enter_Email;

	public @FindBy(xpath="(//input[@type='checkbox'])[2]")
	WebElement I_Accept_Checkbox;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div/div[1]/div[3]/div[2]/img")
	WebElement Proceed_Button;
	
	// Action methods 

	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette Automotive | Sign In"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void enter_Email(String email) {
		Enter_Email.sendKeys(email);	
	}

	public void i_Accept_Checkbox()
	{
		I_Accept_Checkbox.click();
	}

	public void proceed_Button()
	{
		Proceed_Button.click();
	}
}
