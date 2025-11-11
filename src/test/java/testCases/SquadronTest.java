package testCases;
import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.SquadronPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class SquadronTest extends baseClass {

	SquadronPage squadronPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/squadron");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		squadronPage=new SquadronPage(driver); 
	}  


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		squadronPage.pageTitle();
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void  Leader_Board_Button()
	{
		squadronPage. leader_Board_Button();
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 2)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void  Leader_Board_Page_Back_Button()
	{
		squadronPage. leader_Board_Page_Back_Button();
	}


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 3)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void  Pilot_Testimonials_1st_Video() throws InterruptedException
	{
		parentToSwitch(squadronPage.Pilot_Testimonials_1st_Video);
		//squadronPage. pilot_Testimonials_1st_Video();
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 4)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void  Pilot_Testimonials_2nd_Video() throws InterruptedException
	{
		parentToSwitch(squadronPage.Pilot_Testimonials_2nd_Video);
		//squadronPage. pilot_Testimonials_2nd_Video();
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 5)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void  Pilot_Testimonials_3rd_Video() throws InterruptedException
	{
		parentToSwitch(squadronPage.Pilot_Testimonials_3rd_Video);
		//squadronPage. pilot_Testimonials_3rd_Video();
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 6)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void UvSquadron_Activities() throws InterruptedException
	{
		squadronPage.uvSquadron_Activities_1st_Image();
		Thread.sleep(3000);
		squadronPage.uvSquadron_Activities_2nd_Image();
		Thread.sleep(3000);
		squadronPage.uvSquadron_Activities_3rd_Image();
		Thread.sleep(3000);
		squadronPage.uvSquadron_Activities_4rd_Image();
		Thread.sleep(3000);
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 7)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Explore_Wallpapers()
	{
		squadronPage. explore_Wallpapers();
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 8)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Explore_WallpapersPage_Backbutton()
	{
		squadronPage.explore_WallpapersPage_Backbutton();
	}
	




}
