package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import baseClasses.basePage;

public class HomeMainPage extends basePage 
{
	//Constructor

	public HomeMainPage(WebDriver driver)
	{
		super(driver);
	}

	//Locators

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[3]/div/div/div[1]/div[3]/div[1]")
	WebElement Selector_Line1;

	public @FindBy(xpath="//div[text()='EXPLORE']")
	WebElement Superstreet_Explore_Button;

	public @FindBy(xpath="//div[text()='CONFIGURE']")
	WebElement Superstreet_Configure_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[3]/div/div/div[1]/div[3]/div[2]")
	WebElement Selector_Line2;

	public @FindBy(xpath="//div[text()='EXPLORE']")
	WebElement F77mach2_Explore_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[3]/div/div/div[2]/div/div[2]/div[2]")
	WebElement F77mach2_Configure_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[3]/div/div/div[1]/div[3]/div[3]")
	WebElement Selector_Line3;

	public @FindBy(xpath="//div[text()='EXPLORE']")
	WebElement Tesseract_Explore_Button;

	public @FindBy(xpath="(//div[text()='PRE-BOOK'])[1]")
	WebElement Tesseract_Prebook_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[3]/div/div/div[1]/div[3]/div[4]")
	WebElement Selector_Line4;

	public @FindBy(xpath="//div[text()='EXPLORE']")
	WebElement Shockwave_Explore_Button;

	public @FindBy(xpath="(//div[text()='PRE-BOOK'])[1]")
	WebElement Shockwave_Prebook_Button;

	public @FindBy(xpath="(//a[text()='TEST RIDE NOW'])[1]")
	WebElement TestRideNow_Button;

	public @FindBy(xpath="(//div[text()='Configure'])[1]")
	WebElement Superstreet_Configure;

	public @FindBy(xpath="(//div[text()='Configure'])[2]")
	WebElement Mach2_Configure;

	public @FindBy(xpath="(//div[text()='Test Ride'])[1]")
	WebElement Superstreet_Testride;

	public @FindBy(xpath="(//div[text()='Test Ride'])[2]")
	WebElement Mach2_Testride;

	public @FindBy(xpath="(//div[text()='Pre-Book'])[1]")
	WebElement Tesseract_Prebook;

	public @FindBy(xpath="(//div[text()='Pre-Book'])[2]")
	WebElement Shockwave_Prebook;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[7]/div[1]/div[3]/div[1]/button")
	WebElement Geek_Out;

	public @FindBy(id="home-slider-thermal-1-mechanical-play-btn")
	WebElement  Advanced_5Levels_Of_Safety_1st_Video;

	public @FindBy(id="home-slider-electrical-2-technical-play-btn")
	WebElement   Advanced_5Levels_Of_Safety_2nd_Video;

	public @FindBy(id="home-slider-mechanical-3-mechanical-play-btn")
	WebElement  Advanced_5Levels_Of_Safety_3rd_Video;

	public @FindBy(id="home-slider-electronic-&-software-4-technical-play-btn")
	WebElement  Advanced_5Levels_Of_Safety_4th_Video;

	public @FindBy(id="home-slider-page-right-btn") 
	WebElement Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[8]/div/div[1]/div/div[1]")
	WebElement Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[11]/div[2]/div/div[1]/div[2]/div[2]")
	WebElement Explore_Charging; 

	public @FindBy(id="home-slider-easy-to-carry-2-technical-play-btn")
	WebElement Charging_Simplified_Video_Button;
	
	public @FindBy(xpath="(//img[@id='home-slider-page-right-btn'])[2]")
	WebElement Charging_Simplified_Forward_Button;
	
	public @FindBy(xpath="//img[@id='home-slider-page-left-btn']")
	WebElement Charging_Simplified_Backward_Button;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[12]/div[1]/div[1]/div[1]/div[2]/div[2]")
	WebElement Discover_Violette_Ai;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[14]/div[1]/div/div[1]/div[2]/button[2]/div[2]/img")
	WebElement Connected_Experince_Forward_Arrow;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[14]/div[1]/div/div[1]/div[2]/button[1]/div/img")
	WebElement Connected_Experince_Backward_Arrow;

	public @FindBy(xpath="//li[text()='TÜRKIYE']")
	WebElement Expanding_Globally_Turkey;

	public @FindBy(xpath="//li[text()='INDIA']")
	WebElement Expanding_Globally_India;

	public @FindBy(xpath="//li[text()='EUROPE']")
	WebElement Expanding_Globally_Europe;

	public @FindBy(xpath="//li[text()='NEPAL']")
	WebElement Expanding_Globally_Nepal;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[15]/div/div/div[3]/div/div/div[2]/div/div/button[2]")
	WebElement Expanding_Globally_Farword_Arrow_Button;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[15]/div/div/div[3]/div/div/div[2]/div/div/button[1]")
	WebElement Expanding_Globally_Backword_Arrow_Button;

	public @FindBy(xpath="//li[text()='View All']")
	WebElement View_All;

	public @FindBy(xpath="(//button[text()='CHOOSE your RIDE'])[1]")
	WebElement Choose_Your_Ride;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[17]/div[1]/div[2]/div[1]")
	WebElement Discover_Squadron;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[17]/div[1]/div[2]/div[2]")
	WebElement Shop_Airspace;

	//Action methods 

	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette Automotive"))
		{
			System.out.println(title);
		}
		else
		{
			System.out.println("Actual title not matching with the expected title");
		}
	}

	public void selector_Line1() {
		Selector_Line1.click();
	}

	public void superstreet_Explore_Button() {
		Superstreet_Explore_Button.click();
	}

	public void superstreet_Configure_Button() {
		Superstreet_Configure_Button.click();
	}
	public void selector_Line2() {
		Selector_Line2.click();
	}

	public void  f77mach2_Explore_Button() {
		F77mach2_Explore_Button.click();
	}

	public void f77mach2_Configure_Button() {
		F77mach2_Configure_Button.click();
	}

	public void selector_Line3() {
		Selector_Line3.click();
	}

	public void tesseract_Explore_Button() {
		Tesseract_Explore_Button.click();
	}

	public void tesseract_Prebook_Button() {
		Tesseract_Prebook_Button.click();
	}

	public void selector_Line4() {
		Selector_Line4.click();
	}

	public void shockwave_Explore_Button() {
		Shockwave_Explore_Button.click();
	}

	public void shockwave_Prebook_Button() {
		Shockwave_Prebook_Button.click();
	}

	public void  testRideNow_Button() {
		TestRideNow_Button.click();
	}


	public void superstreet_Configure() {
		Superstreet_Configure.click();
	}	


	public void mach2_Configure() {
		Mach2_Configure.click();
	}

	public void superstreet_Testride() {
		Superstreet_Testride.click();
	}	

	public void mach2_Testride() {
		Mach2_Testride.click();
	}		

	public void tesseract_Prebook() {
		Tesseract_Prebook.click();
	}

	public void shockwave_Prebook() {
		Shockwave_Prebook.click();
	}	

	public void geek_Out() {
		Geek_Out.click();
	}	

	public void advanced_5Levels_Of_Safety_1st_Video()
	{
		Advanced_5Levels_Of_Safety_1st_Video.click();	
	}

	public void advanced_5Levels_Of_Safety_2nd_Video()
	{
		Advanced_5Levels_Of_Safety_2nd_Video.click();	
	}

	public void advanced_5Levels_Of_Safety_3rd_Video()
	{
		Advanced_5Levels_Of_Safety_3rd_Video.click();	
	}

	public void advanced_5Levels_Of_Safety_4th_Video()
	{
		Advanced_5Levels_Of_Safety_4th_Video.click();	
	}

	public void advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button()
	{
		Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button.click();	
	}

	public void advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button() 
	{
		Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button.click();	
	}

	public void explore_Charging() throws InterruptedException
	{
		Explore_Charging.click();
	}	
	
	public void charging_Simplified_Video_Button() {
		Charging_Simplified_Video_Button.click();
	}	
	
	public void charging_Simplified_Forward_Button() {
		Charging_Simplified_Forward_Button.click();
	}	
	
	public void charging_Simplified_Backward_Button() {
		Charging_Simplified_Backward_Button.click();
	}	

	public void discover_Violette_Ai() throws InterruptedException {
		Actions act = new Actions(driver);
		act.moveToElement(Discover_Violette_Ai).click().build().perform();
		Thread.sleep(3000);
	}    	 

	public void connected_Experince_Forword_Arrow() {
		Connected_Experince_Forward_Arrow.click();
	}	

	public void connected_Experince_Backword_Arrow() {
		Connected_Experince_Backward_Arrow.click();
	}	

	public void expanding_Globally_Turkey() {
		Expanding_Globally_Turkey.click();
	}

	public void expanding_Globally_India() {
		Expanding_Globally_India.click();
	}

	public void  expanding_Globally_Europe() {
		Expanding_Globally_Europe.click();
	}

	public void expanding_Globally_Nepal() {
		Expanding_Globally_Nepal.click();
	}
	
	public void expanding_Globally_Farword_Arrow_Button(){
		Expanding_Globally_Farword_Arrow_Button.click();
	}
	
	public void expanding_Globally_Backword_Arrow_Button() {
		Expanding_Globally_Backword_Arrow_Button.click();
	}

	public void view_All() {
		View_All.click();
	}
	
	public void choose_Your_Ride() {
		Choose_Your_Ride.click();
	}

	public void discover_Squadron() {
		Discover_Squadron.click();
	}

	public void shop_Airspace() {
		Shop_Airspace.click();
	}
}
