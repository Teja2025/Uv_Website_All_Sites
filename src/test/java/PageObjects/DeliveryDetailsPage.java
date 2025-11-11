package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class DeliveryDetailsPage extends basePage{
	
	//Constructor
	public DeliveryDetailsPage(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	public @FindBy(xpath="(//input[@placeholder='VOLLSTÄNDIGER NAME'])[1]")
    WebElement Enter_Name;
	
	public @FindBy(xpath="//input[@id='react-select-3-input']")
    WebElement Country;
	
	public @FindBy(xpath="//div[text()='GERMANY']")
    WebElement Germany;
	
	public @FindBy(xpath="//input[@placeholder='POSTAL CODE']")
    WebElement Enter_Postal_Code;
	
	public @FindBy(id="phone-text")
    WebElement Enter_Phone_Number;
	
	public @FindBy(xpath="//input[@type='checkbox']")
    WebElement Check_Box;
	
	public @FindBy(xpath="//div[text()='PROCEED']")
    WebElement Proceed_Button;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div/div[1]/div[1]/div[3]/div[2]")
    WebElement Configure_Your_Ride;
	
	public @FindBy(xpath="(//div[text()='SIGN OUT'])[1]")
    WebElement Sign_Out;
	
	
	//Action Methods
	
	public void enter_Name(String name) {
		Enter_Name.sendKeys(name);
	}
	
	public void enter_Postal_Code(String postalcode) {
		Enter_Postal_Code.sendKeys(postalcode);
	}
	
	public void enter_Phone_Number(String phonenumber) {
		Enter_Phone_Number.sendKeys(phonenumber);
	}
	
	public void check_Box() {
		Check_Box.click();
	}
	
	public void proceed_Button() {
		Proceed_Button.click();
	}
	
	public void configure_Your_Ride() {
		Configure_Your_Ride.click();
	}
	
	public void sign_Out() {
		Sign_Out.click();
	}
	
}
