package PageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import baseClasses.basePage;

public class SquadronPage extends basePage {

	//Constructor

	public SquadronPage(WebDriver driver)
	{
		super(driver);
	}

	//Location

	public @FindBy(xpath="//button[text()='GO TO LEADERBOARD']")
	WebElement Leader_Board_Button;

	public @FindBy(xpath="//span[text()='BACK']")
	WebElement Leader_Board_Page_Back_Button;

	public @FindBy(xpath="(//img[contains(@alt,'Ultraviolette EV Review')])[16]")
	WebElement Pilot_Testimonials_1st_Video;

	public @FindBy(xpath="(//img[contains(@alt,'Ultraviolette EV Review')])[21]")
	WebElement Pilot_Testimonials_2nd_Video;

	public @FindBy(xpath="(//img[contains(@alt,'Ultraviolette EV Review')])[26]")
	WebElement Pilot_Testimonials_3rd_Video;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[6]/div[3]/div/div/div/div/div/div/div/div[1]/div/div/div")
	WebElement UvSquadron_Activities_1st_Image;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[6]/div[3]/div/div/div/div/div/div/div/div[2]/div/div/div")
	WebElement UvSquadron_Activities_2nd_Image;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[6]/div[3]/div/div/div/div/div/div/div/div[3]/div/div/div")
	WebElement UvSquadron_Activities_3rd_Image;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[6]/div[3]/div/div/div/div/div/div/div/div[4]/div/div/div")
	WebElement UvSquadron_Activities_4th_Image;

	public @FindBy(xpath="//span[text()='EXPLORE WALLPAPERS']")
	WebElement Explore_Wallpapers;

	public @FindBy(xpath="//span[text()='BACK']")
	WebElement Explore_WallpapersPage_Backbutton;
	

	//Action methods 

	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette Automotive | Squadron"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void leader_Board_Button()
	{
		Leader_Board_Button.click();
	}

	public void leader_Board_Page_Back_Button()
	{
		Leader_Board_Page_Back_Button.click();
	}

	public void pilot_Testimonials_1st_Video()
	{
		Pilot_Testimonials_1st_Video.click();
	}

	public void  pilot_Testimonials_2nd_Video()
	{
		Pilot_Testimonials_2nd_Video.click();
	}

	public void pilot_Testimonials_3rd_Video()
	{
		Pilot_Testimonials_3rd_Video.click();
	}

	public void uvSquadron_Activities_1st_Image()
	{
		Actions a=new Actions(driver);
		a.dragAndDrop(UvSquadron_Activities_1st_Image,UvSquadron_Activities_2nd_Image).build().perform();
	}

	public void uvSquadron_Activities_2nd_Image()
	{
		Actions a=new Actions(driver);
		a.dragAndDrop(UvSquadron_Activities_2nd_Image,UvSquadron_Activities_3rd_Image).build().perform();
	}

	public void uvSquadron_Activities_3rd_Image()
	{
		Actions a=new Actions(driver);
		a.dragAndDrop(UvSquadron_Activities_3rd_Image,UvSquadron_Activities_4th_Image).build().perform();
	}

	public void uvSquadron_Activities_4rd_Image()
	{
		Actions a=new Actions(driver);
		a.dragAndDrop(UvSquadron_Activities_3rd_Image,UvSquadron_Activities_2nd_Image).build().perform();
	}

	public void explore_Wallpapers()
	{
		Explore_Wallpapers.click();
	}
	
	public void explore_WallpapersPage_Backbutton()
	{
		Explore_WallpapersPage_Backbutton.click();
	}

}
