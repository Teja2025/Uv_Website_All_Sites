package testCases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;
import PageObjects.BookTestRidePage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;


public class BookTestRideTest extends baseClass 
{
	BookTestRidePage bookTestRidePage;
		
	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/testride");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		bookTestRidePage=new BookTestRidePage(driver); 
	} 
	
	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void Choose_Motorcycle() throws InterruptedException
	{
		waitForElementToBeClickable(bookTestRidePage.Choose_Motorcycle);
		bookTestRidePage.choose_Motorcycle();
		Thread.sleep(3000);
		
	}
	
	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(bookTestRidePage.Enter_Name);
		bookTestRidePage.enter_Name("6576gfgfv");
		Thread.sleep(3000);
		bookTestRidePage.Enter_Name.clear();
		Thread.sleep(3000);
		bookTestRidePage.enter_Name("Testing");
	}
	
	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Mobile_Number() throws InterruptedException
	{
		waitForElementToBeClickable(bookTestRidePage.Mobile_Number);
		bookTestRidePage.mobile_Number("657667687gfgfv");
		Thread.sleep(3000);
		bookTestRidePage.Mobile_Number.clear();
		Thread.sleep(3000);
		bookTestRidePage.mobile_Number("8152946391");
	}
	
	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Enter_Email() throws InterruptedException
	{
		waitForElementToBeClickable(bookTestRidePage.Enter_Email);
		bookTestRidePage.enter_Email("gtfygujgj.com");
		Thread.sleep(3000);
		bookTestRidePage.Enter_Email.clear();
		Thread.sleep(3000);
		bookTestRidePage.enter_Email("tejashwini.c@gmail.com");
	}
	
	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Space_Station() throws InterruptedException
	{
		waitForElementToBeClickable(bookTestRidePage.Space_Station);
		bookTestRidePage.space_Station();
		Thread.sleep(3000);
		
	}
	
	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Enter_Pincode() throws InterruptedException
	{
		waitForElementToBeClickable(bookTestRidePage.Enter_Pincode);
		bookTestRidePage.enter_Pincode("65BHG");
		Thread.sleep(3000);
		bookTestRidePage.Enter_Pincode.clear();
		Thread.sleep(3000);
		bookTestRidePage.enter_Pincode("565656");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Book_Button() throws InterruptedException
	{
		waitForElementToBeClickable(bookTestRidePage.Book_Button);
		bookTestRidePage.book_Button();
		Thread.sleep(3000);
		
	}
	
}
