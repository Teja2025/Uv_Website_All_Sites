package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import baseClasses.basePage;

public class PressPage extends basePage{

	// Constructor
	public PressPage(WebDriver driver)
	{
		super(driver);
	}

	//  Locators

	// Top_News

	public @FindBy(xpath="//*[@id=\"card-9\"]/a")
	WebElement Read_More_Selector_Line10; 

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[10]/div")
	WebElement Read_More_Button10;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[9]/div")
	WebElement Read_More_Selector_Line9;

	public @FindBy(xpath="//*[@id=\"card-8\"]/a")
	WebElement Read_More_Button9;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[8]/div")
	WebElement Read_More_Selector_Line8;

	public @FindBy(xpath="//*[@id=\"card-7\"]/a")
	WebElement Read_More_Button8;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[7]/div")
	WebElement Read_More_Selector_Line7;

	public @FindBy(xpath="//*[@id=\"card-6\"]/a")
	WebElement Read_More_Button7;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[6]/div")
	WebElement Read_More_Selector_Line6;

	public @FindBy(xpath="//*[@id=\"card-5\"]/a")
	WebElement Read_More_Button6;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[5]/div")
	WebElement Read_More_Selector_Line5;

	public @FindBy(xpath="//*[@id=\"card-4\"]/a")
	WebElement Read_More_Button5;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[4]/div")
	WebElement Read_More_Selector_Line4;

	public @FindBy(xpath="//*[@id=\"card-3\"]/a")
	WebElement Read_More_Button4;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[3]/div")
	WebElement Read_More_Selector_Line3;

	public @FindBy(xpath="//*[@id=\"card-2\"]/a")
	WebElement Read_More_Button3;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[2]/div")
	WebElement Read_More_Selector_Line2;

	public @FindBy(xpath="//*[@id=\"card-1\"]/a")
	WebElement Read_More_Button2;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[1]/div[2]/div[2]/div[1]/div")
	WebElement Read_More_Selector_Line1;

	public @FindBy(xpath="//*[@id=\"card-0\"]/a")
	WebElement Read_More_Button1;

	// Uv_Stories

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[1]/div[1]/img")
	WebElement Uv_Stories_1st_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[2]/div[1]/img")
	WebElement Uv_Stories_2nd_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[3]/div[1]/img")
	WebElement Uv_Stories_3rd_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[4]/div[1]/img")
	WebElement Uv_Stories_4th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[5]/div[1]/img")
	WebElement Uv_Stories_5th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[6]/div[1]/img")
	WebElement Uv_Stories_6th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[7]/div[1]/img")
	WebElement Uv_Stories_7th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[8]/div[1]/img")
	WebElement Uv_Stories_8th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[9]/div[1]/img")
	WebElement Uv_Stories_9th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[10]/div[1]/img")
	WebElement Uv_Stories_10th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[11]/div[1]/img")
	WebElement Uv_Stories_11th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[12]/div[1]/img")
	WebElement Uv_Stories_12th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[13]/div[1]/img")
	WebElement Uv_Stories_13th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[14]/div[1]/img")
	WebElement Uv_Stories_14th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[15]/div[1]/img")
	WebElement Uv_Stories_15th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[16]/div[1]/img")
	WebElement Uv_Stories_16th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[17]/div[1]/img")
	WebElement Uv_Stories_17th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[18]/div[1]/img")
	WebElement Uv_Stories_18th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[19]/div[1]/img")
	WebElement Uv_Stories_19th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[20]/div[1]/img")
	WebElement Uv_Stories_20th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/button")
	WebElement View_More_Button;

	// Award_Section

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[4]/div/div[1]/p/span[2]")
	WebElement Award_Section;


	//  Read_More

	public @FindBy(xpath="//button[text()='Read More']")
	WebElement Read_More_Button;

	//  Choose_Your_Ride

	public @FindBy(xpath="(//button[text()='CHOOSE YOUR RIDE'])[1]")
	WebElement Choose_Your_Ride_Button;




	//  Action_Methods

	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette Automotive | Press"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void read_More_Selector_Line10()
	{
		Read_More_Selector_Line10.click();
	}

	public void read_More_Selector_Line9()
	{
		Read_More_Selector_Line9.click();
	}

	public void read_More_Selector_Line8()
	{
		Read_More_Selector_Line8.click();
	}

	public void read_More_Selector_Line7()
	{
		Read_More_Selector_Line7.click();
	}

	public void read_More_Selector_Line6()
	{
		Read_More_Selector_Line6.click();
	}

	public void read_More_Selector_Line5()
	{
		Read_More_Selector_Line5.click();
	}

	public void read_More_Selector_Line4()
	{
		Read_More_Selector_Line4.click();
	}

	public void read_More_Selector_Line3()
	{
		Read_More_Selector_Line3.click();
	}

	public void read_More_Selector_Line2()
	{
		Read_More_Selector_Line2.click();
	}

	public void read_More_Selector_Line1()
	{
		Read_More_Selector_Line1.click();
	}
	public void read_More_Button1()
	{
		Read_More_Button1.click();
	}

	public void view_More_Button()
	{
		View_More_Button.click();
	}

	public void read_More_Button()
	{
		Read_More_Button.click();
	}

	public void choose_Your_Ride_Button()
	{
		Choose_Your_Ride_Button.click();

	}

}
