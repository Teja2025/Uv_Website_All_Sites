package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class AboutPage extends basePage {

	//Constructor
	public AboutPage(WebDriver driver)
	{
		super(driver);
	}

	//Locators
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]")
	WebElement Page_Heading;

	public @FindBy(xpath="(//img[@alt='ultraviolette logo'])[2]")
	WebElement Footer_Logo;

	//Action Methods
	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("About Ultraviolette | Our Vision and Mission"))
		{
			System.out.println(title);
		}
		else
		{
			System.out.println("Actual title not matching with the expected title");
		}
	}

	public void pageHeading()
	{
		String heading=Page_Heading.getText();
		if(heading.equals("ABOUT"))
		{
			System.out.println(heading);
		}
		else
		{
			System.out.println("Actual heading not matching with the expected heading");
		}
	}

}
