package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import baseClasses.basePage;

public class NewLocationPage extends basePage{
	
	public NewLocationPage(WebDriver driver) {
    super(driver);
}
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div[3]/div/div[3]")
	WebElement Uv_Space_Station_Farword_Arrow;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div[3]/div/div[1]")
	WebElement Uv_Space_Station_Backword_Arrow;
	
	
	public @FindBy(xpath="//div[text()='ENTER THE SPACE']")
	WebElement Enter_The_Space;
	
	public @FindBy(xpath="//*[name()='path' and contains(@d,'M12 22C6.4')]")
	WebElement Close_Button;
	
	public @FindBy(xpath="(//a[text()='TEST RIDE NOW'])[1]")
	WebElement Test_Ride_Now;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[6]/div/div[1]/div[2]/div[2]")
	WebElement TechDesign_Lifestyle_Farword_Arrow;
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[6]/div/div[1]/div[2]/div[1]")
	WebElement TechDesign_Lifestyle_Backword_Arrow;
	
	public @FindBy(xpath="//a[text()='ENQUIRE NOW']")
	WebElement Enquire_Now;
	
	public @FindBy(xpath="//img[@class='w-full']")
	WebElement Book_Your_F77;
	
	
	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals(""))
		{
			System.out.println(title);
		}
		else
		{
			System.out.println("Actual title not matching with the expected title");
		}
	}
	
	public void uv_Space_Station_Farword_Arrow() {
		Uv_Space_Station_Farword_Arrow.click();
	}
	
	public void uv_Space_Station_Backword_Arrow() {
		Uv_Space_Station_Backword_Arrow.click();
	}
	
	public void enter_The_Space() {
		Enter_The_Space.click();		
}
	
	public void close_Button() {
		Close_Button.click();		
}
	public void test_Ride_Now() {
		Test_Ride_Now.click();		
}

	public void techDesign_Lifestyle_Farword_Arrow() {
		TechDesign_Lifestyle_Farword_Arrow.click();		
}
	
	public void techDesign_Lifestyle_Backword_Arrow() {
		TechDesign_Lifestyle_Backword_Arrow.click();		
}
	
	public void enquire_Now() {
		Enquire_Now.click();	
}
	
	public void book_Your_F77() {
		Book_Your_F77.click();	
}
}
