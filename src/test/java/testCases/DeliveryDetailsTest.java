package testCases;
import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.DeliveryDetailsPage;
import PageObjects.SignInPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class DeliveryDetailsTest extends baseClass
{
	SignInPage signInPage;
	DeliveryDetailsPage deliveryDetailsPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/signin");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		signInPage=new SignInPage(driver); 
		deliveryDetailsPage=new DeliveryDetailsPage(driver); 
	}  

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Enter_Email()
	{
		signInPage.enter_Email("vidis35045@knilok.com");
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void I_Accept_Checkbox()
	{
		signInPage.i_Accept_Checkbox();
	}


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 2)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Proceed_Button() throws InterruptedException
	{
		signInPage.proceed_Button();
		Thread.sleep(8000);	
		signInPage.proceed_Button();
		Thread.sleep(5000);	
	}

	@Test(description=".",priority = 3)
	@Feature("")
	@Description("")
	public void enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(deliveryDetailsPage.Enter_Name);
		deliveryDetailsPage.enter_Name("Testing");
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 4)
	@Feature("")
	@Description("")
	public void enter_Postal_Code() throws InterruptedException
	{
		deliveryDetailsPage.enter_Postal_Code("57656TT5");
		Thread.sleep(3000);
		deliveryDetailsPage.Enter_Postal_Code.clear();
		Thread.sleep(3000);
		deliveryDetailsPage.enter_Postal_Code("560071");
	}

	@Test(description=".",priority = 5)
	@Feature("")
	@Description("")
	public void enter_Phone_Number() throws InterruptedException
	{
		deliveryDetailsPage.enter_Phone_Number("576565");
		Thread.sleep(3000);
		deliveryDetailsPage.Enter_Phone_Number.clear();
		Thread.sleep(3000);
		deliveryDetailsPage.enter_Phone_Number("8152946391");
	}

	@Test(description=".",priority = 6)
	@Feature("")
	@Description("")
	public void check_Box()
	{
		deliveryDetailsPage.check_Box();
	}

	@Test(description=".",priority = 7)
	@Feature("")
	@Description("")
	public void proceed_Button()
	{
		deliveryDetailsPage.proceed_Button();
	}

	@Test(description=".",priority = 8)
	@Feature("")
	@Description("")
	public void Configure_Your_Ride() throws InterruptedException 
	{
		waitForElementToBeVisible(deliveryDetailsPage.Configure_Your_Ride);
		deliveryDetailsPage.configure_Your_Ride();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 9)
	@Feature("")
	@Description("")
	public void Sign_Out() throws InterruptedException
	{
		deliveryDetailsPage.sign_Out();
		Thread.sleep(3000);
	}

}
