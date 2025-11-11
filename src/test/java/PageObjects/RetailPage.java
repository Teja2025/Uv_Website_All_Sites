package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class RetailPage extends basePage {

	public RetailPage(WebDriver driver)
	{
		super(driver);
	}

	public @FindBy(xpath="(//a[text()='APPLY NOW'])[1]")
	WebElement Apply_Now;
	
	public @FindBy(xpath="(//div[text()='ENTER THE SPACE'])")
	WebElement Enter_The_Space;
	
	public @FindBy(xpath="//*[name()='path' and contains(@d,'M12 22C6.4')]")
	WebElement Close_Button;

	public @FindBy(xpath="")
	WebElement TechDesign_Lifestyle_Farword_Arrow;
	
	public @FindBy(xpath="")
	WebElement TechDesign_Lifestyle_Backword_Arrow;

	public @FindBy(xpath="//a[text()='JOIN ULTRAVIOLETTE']")
	WebElement Join_Ultraviolette;

	public void apply_Now() {
		Apply_Now.click();		
	}
	
	public void enter_The_Space() {
		Enter_The_Space.click();		
	}
	
	public void close_Button() {
		Close_Button.click();		
}
	
	public void techDesign_Lifestyle_Farword_Arrow() {
		TechDesign_Lifestyle_Farword_Arrow.click();		
}
	
	public void techDesign_Lifestyle_Backword_Arrow() {
		TechDesign_Lifestyle_Backword_Arrow.click();		
}
	public void join_Ultraviolette() {
		Join_Ultraviolette.click();		
}

}
