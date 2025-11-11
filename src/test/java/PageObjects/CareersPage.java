package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class CareersPage extends basePage{

	//Constructor 

	public CareersPage(WebDriver driver)
	{
		super(driver);
	}

	//Locators 

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[1]/div[1]/div/button/div/div")
	WebElement Work_With_Us_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[3]/div[2]/img")
	WebElement  Step_Into_The_Future_Video_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[4]/div[2]/div/button[2]")
	WebElement  First_Image_Farword_Arrow;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[4]/div[2]/div/button[1]")
	WebElement  First_Image_Backword_Arrow;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[5]/div[2]/div/button[2]")
	WebElement  Second_Image_Farword_Arrow;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[5]/div[2]/div/button[1]")
	WebElement Second_Image_Backword_Arrow;

	public @FindBy(xpath="//input[@type='text']")
	WebElement Search_Field;

	public @FindBy(xpath="//a[text()='SSE / Lead Software Engineer']")
	WebElement Lead;


	//Action methods 

	public void work_With_Us_Button()
	{
		Work_With_Us_Button.click();
	}

	public void step_Into_The_Future_Video_Button() {

		Step_Into_The_Future_Video_Button.click();

	} 

	public void first_Image_Farword_Arrow()
	{
		First_Image_Farword_Arrow.click();
	}

	public void first_Image_Backword_Arrow()
	{
		First_Image_Backword_Arrow.click();
	}

	public void second_Image_Farword_Arrow()
	{
		Second_Image_Farword_Arrow.click();
	}

	public void second_Image_Backword_Arrow()
	{
		Second_Image_Backword_Arrow.click();
	}

	public void lead()
	{
		Lead.click();
	}

}
