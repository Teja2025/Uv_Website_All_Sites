
package testCases;
import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.SignInPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class SignInTest extends baseClass{
	
	SignInPage signInPage;
	
	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/signin");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		signInPage=new SignInPage(driver); 
	}  



	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle() throws InterruptedException
	{
		signInPage.pageTitle();
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Enter_Email()
	{
		signInPage.enter_Email("lokifep108@knilok.com");
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 2)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void I_Accept_Checkbox()
	{
		signInPage.i_Accept_Checkbox();
	}


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 3)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Proceed_Button() throws InterruptedException
	{
		signInPage.proceed_Button();
		Thread.sleep(5000);	
		signInPage.proceed_Button();
	}

}
