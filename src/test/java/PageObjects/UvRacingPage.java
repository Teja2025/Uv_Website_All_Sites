package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class UvRacingPage extends basePage {
	
	//Constructor 
	public UvRacingPage(WebDriver driver)
	{
		super(driver);
	}
	
	// Locators 
	public @FindBy(xpath="(//div[text()='PLAY VIDEO'])[1]")
	WebElement Landing_Page_Play_Video_Button;
	
	public @FindBy(id="bhadwa")
	WebElement Landing_Page_Video_Close_Button;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[1]/div[1]/div/div/img")
	WebElement Image_1st;
	
	public @FindBy(id="slider-slider-f99-gallary-image-or-video-slider-f99-gallary-image-or-video-2982-img")
	WebElement Images_2nd;
	
	public @FindBy(xpath="//div[text()='265']")
	WebElement F99_Values;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[1]/div[3]/img")
	WebElement Image_3rd;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[1]/div[4]/img")
	WebElement Image_4th;
	
	public @FindBy(xpath="//div[text()='F99 - TRACK SPEC']")
	WebElement F99_Track_Spec;
	
	public @FindBy(xpath="//div[text()='THE APEX PREDATOR']")
	WebElement The_Apex_Predator;
	
	public @FindBy(xpath="//div[text()='ACTIVE AERODYNAMICS']")
	WebElement Active_Aerodynamics;
	
	public @FindBy(xpath="//div[text()='THIS SORTIE NEVER ENDS']")
	WebElement Sortie_Never_Ends;
	
	public @FindBy(xpath="//div[text()='I am Interested']")
	WebElement Iam_Interested_Button;
	
	
	//Action Method
	
	public void landing_Page_Play_Video_Button()
	{
		Landing_Page_Play_Video_Button.click();
	}
	
	public void landing_Page_Video_Close_Button() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Landing_Page_Video_Close_Button).click().perform();
		Thread.sleep(3000);
		
	}
	
	public void iam_Interested_Button()
	{
		Iam_Interested_Button.click();
	}

}
