package PageObjects;                            
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class ContactPage extends basePage {

	//Constructor
	public ContactPage (WebDriver driver)
	{
		super(driver);
	}

	//Locators
	
	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div/div[2]/div[1]")
	WebElement page_heading; 
	
	public @FindBy(xpath="//a[text()='info@ultraviolette.com']")
	WebElement General_query; 

	public @FindBy(xpath="//a[text()='support@ultraviolette.com']")
	WebElement Grievances;

	public	@FindBy(xpath="//a[text()='careers@ultraviolette.com']")
	WebElement Careers;

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div/div[2]/div[2]/div[4]/div[2]")
	WebElement Uv_Headquarters;

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[3]/a/div/img")
	WebElement uv_hanger;

	// Action Methods
	
	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Contact Ultraviolette | Reach Out for Support"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}
	
	public void pageHeading()
	{
		String heading=page_heading.getText();
		if(heading.equals("CONTACT"))
		{
			System.out.println(heading);	
		}
		else
		{
			System.out.println("Heading not matching");
		}
	}

	public void generalQuery()
	{
		General_query.click();
	}

	public void grievances()
	{
		Grievances.click();
	}

	public void careers()
	{
		Careers.click();
	}

	public void uvHeadquarters()
	{
		String text=Uv_Headquarters.getText();
		if(text.equals("Address: No. 529, 530, Intermediate Ring Rd, Krishna Reddy Layout, Amarjyoti Layout, Domlur, Bengaluru, Karnataka 560071"))
		{
			System.out.println(text);	
		}
		else
		{
			System.out.println("Address not matching");
		}
		
	}

}
