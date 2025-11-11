package testCases;

import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import java.awt.AWTException;
import java.time.Duration;
import PageObjects.FaqsPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class FaqsTest extends baseClass {

	FaqsPage faqsPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/faq");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		faqsPage=new FaqsPage(driver); 
	}  

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		faqsPage.pageTitle();
	}

	@Test(description=".",priority = 1)
	@Feature("")
	@Description(".")
	public void F77_Mach2_Specsheet() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.F77_Mach2_Specsheet);
		waitForElementToBeClickable(faqsPage.F77_Mach2_Specsheet);
		parentToSwitch(faqsPage.F77_Mach2_Specsheet);
		Thread.sleep(3000);

	}

	@Test(description=".",priority = 2)
	@Feature("")
	@Description(".")
	public void F77_Mach2_Contact() throws AWTException, InterruptedException
	{
		waitForElementToBeVisible(faqsPage.F77_Mach2_Contact);
		waitForElementToBeClickable(faqsPage.F77_Mach2_Contact);
		faqsPage.f77_Mach2_Contact();
		Thread.sleep(3000);
		robotclass();
	}

	//	@Test(description=".",priority = 3)
	//	@Feature("")
	//	@Description(".")
	//	public void F77_Mach2_Email() throws InterruptedException, AWTException
	//	{
	//		waitForElementToBeVisible(faqsPage.F77_Mach2_Email);
	//		waitForElementToBeClickable(faqsPage.F77_Mach2_Email);
	//		faqsPage.f77_Mach2_Email();
	//		Thread.sleep(3000);
	//		robotclass();
	//	}

	@Test(description=".",priority = 3)
	@Feature("")
	@Description(".")
	public void F77_Mach2_Configure() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.F77_Mach2_Configure);
		waitForElementToBeClickable(faqsPage.F77_Mach2_Configure);
		parentToSwitch(faqsPage.F77_Mach2_Configure);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 4)
	@Feature("")
	@Description(".")
	public void F77_Mach2_Smarttech() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.F77_Mach2_Smarttech);
		waitForElementToBeClickable(faqsPage.F77_Mach2_Smarttech);
		parentToSwitch(faqsPage.F77_Mach2_Smarttech);
		Thread.sleep(3000);
	}


	@Test(description=".",priority = 5)
	@Feature("")
	@Description(".")
	public void F77_Mach2_Configure2() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.F77_Mach2_Configure2);
		waitForElementToBeClickable(faqsPage.F77_Mach2_Configure2);
		parentToSwitch(faqsPage.F77_Mach2_Configure2);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 6)
	@Feature("")
	@Description(".")
	public void  F77_Superstreet() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.F77_Superstreet);
		waitForElementToBeClickable(faqsPage.F77_Superstreet);
		faqsPage.f77_Superstreet();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 7)
	@Feature("")
	@Description(".")
	public void F77_Superstreet_Configure() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.F77_Superstreet_Configure);
		waitForElementToBeClickable(faqsPage.F77_Superstreet_Configure);
		parentToSwitch(faqsPage.F77_Superstreet_Configure);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 8)
	@Feature("")
	@Description(".")
	public void Street_Talk() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Street_Talk);
		waitForElementToBeClickable(faqsPage.Street_Talk);
		faqsPage.street_Talk();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 9)
	@Feature("")
	@Description(".")
	public void Product() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Product);
		waitForElementToBeClickable(faqsPage.Product);
		faqsPage.product();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 10)
	@Feature("")
	@Description(".")
	public void General_Terms_And_Condition() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.General_Terms_And_Condition);
		waitForElementToBeClickable(faqsPage.General_Terms_And_Condition);
		parentToSwitch(faqsPage.General_Terms_And_Condition);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 11)
	@Feature("")
	@Description(".")
	public void General_Squadron() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.General_Squadron);
		waitForElementToBeClickable(faqsPage.General_Squadron);
		parentToSwitch(faqsPage.General_Squadron);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 12)
	@Feature("")
	@Description(".")
	public void General_Youtube_Video1() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.General_Youtube_Video1);
		waitForElementToBeClickable(faqsPage.General_Youtube_Video1);
		parentToSwitch(faqsPage.General_Youtube_Video1);
		Thread.sleep(3000);
	}
	@Test(description=".",priority = 13)
	@Feature("")
	@Description(".")
	public void General_Youtube_Video2() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.General_Youtube_Video2);
		waitForElementToBeClickable(faqsPage.General_Youtube_Video2);
		parentToSwitch(faqsPage.General_Youtube_Video2);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 14)
	@Feature("")
	@Description(".")
	public void Battery() throws InterruptedException
	{
		scrollToElement(faqsPage.Product);
		waitForElementToBeVisible(faqsPage.Battery);
		waitForElementToBeClickable(faqsPage.Battery);
		faqsPage.battery();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 15)
	@Feature("")
	@Description(".")
	public void Range() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Range);
		waitForElementToBeClickable(faqsPage.Range);
		faqsPage.range();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 16)
	@Feature("")
	@Description(".")
	public void Charging() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Charging);
		waitForElementToBeClickable(faqsPage.Charging);
		faqsPage.charging();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 17)
	@Feature("")
	@Description(".")
	public void Warranty() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Warranty);
		waitForElementToBeClickable(faqsPage.Warranty);
		faqsPage.warranty();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 18)
	@Feature("")
	@Description(".")
	public void Warranty_Terms_And_Conditions() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Warranty_Terms_And_Conditions);
		waitForElementToBeClickable(faqsPage.Warranty_Terms_And_Conditions);
		parentToSwitch(faqsPage.Warranty_Terms_And_Conditions);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 19)
	@Feature("")
	@Description(".")
	public void Sales() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-500);");
		waitForElementToBeVisible(faqsPage.Sales);
		waitForElementToBeClickable(faqsPage.Sales);
		faqsPage.sales();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 20)
	@Feature("")
	@Description(".")
	public void Testride_Testride() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Testride_Testride);
		waitForElementToBeClickable(faqsPage.Testride_Testride);
		parentToSwitch(faqsPage.Testride_Testride);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 21)
	@Feature("")
	@Description(".")
	public void Booking() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Booking);
		waitForElementToBeClickable(faqsPage.Booking);
		faqsPage.booking();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 22)
	@Feature("")
	@Description(".")
	public void Finance() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Finance);
		waitForElementToBeClickable(faqsPage.Finance);
		faqsPage.finance();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 23)
	@Feature("")
	@Description(".")
	public void Finance_Contact_Number() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(faqsPage.Finance_Contact_Number);
		waitForElementToBeClickable(faqsPage.Finance_Contact_Number);
		faqsPage.finance_Contact_Number();
		Thread.sleep(3000);
		robotclass();

	}

	//	@Test(description=".",priority = 17)
	//	@Feature("")
	//	@Description(".")
	//	public void Finance_Email() throws InterruptedException
	//	{
	//	waitForElementToBeVisible(faqsPage.Finance_Email);
	//	waitForElementToBeClickable(faqsPage.Finance_Email);
	//		faqsPage.finance_Email();
	//		Thread.sleep(3000);
	//	}

	@Test(description=".",priority = 24)
	@Feature("")
	@Description(".")
	public void Purchase() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Purchase);
		waitForElementToBeClickable(faqsPage.Purchase);
		faqsPage.purchase();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 25)
	@Feature("")
	@Description(".")
	public void Accessories() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Accessories);
		waitForElementToBeClickable(faqsPage.Accessories);
		faqsPage.accessories();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 26)
	@Feature("")
	@Description(".")
	public void Service() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Service);
		waitForElementToBeClickable(faqsPage.Service);
		faqsPage.service();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 27)
	@Feature("")
	@Description(".")
	public void Service_Frequency() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Service_Frequency);
		waitForElementToBeClickable(faqsPage.Service_Frequency);
		faqsPage.service_Frequency();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 28)
	@Feature("")
	@Description(".")
	public void Free_Service() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Free_Service);
		waitForElementToBeClickable(faqsPage.Free_Service);
		faqsPage.free_Service();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 29)
	@Feature("")
	@Description(".")
	public void Service_Scheduling() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Service_Scheduling);
		waitForElementToBeClickable(faqsPage.Service_Scheduling);
		faqsPage.service_Scheduling();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 30)
	@Feature("")
	@Description(".")
	public void Service_Scheduling_Contact_Number() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(faqsPage.Service_Scheduling_Contact_Number);
		waitForElementToBeClickable(faqsPage.Service_Scheduling_Contact_Number);
		faqsPage.service_Scheduling_Contact_Number();
		Thread.sleep(3000);
		robotclass();
	}

	//	@Test(description=".",priority = 31)
	//	@Feature("")
	//	@Description(".")
	//	public void Service_Scheduling_Email() throws InterruptedException
	//	{
	//		waitForElementToBeVisible(faqsPage.Service_Scheduling_Email);
	//		waitForElementToBeClickable(faqsPage.Service_Scheduling_Email);
	//		faqsPage.service_Scheduling_Email();
	//		Thread.sleep(3000);
	//	}

	@Test(description=".",priority = 31)
	@Feature("")
	@Description(".")
	public void Rsa() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Rsa);
		waitForElementToBeClickable(faqsPage.Rsa);
		faqsPage.rsa();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 32)
	@Feature("")
	@Description(".")
	public void Home_Maintenance() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Home_Maintenance);
		waitForElementToBeClickable(faqsPage.Home_Maintenance);
		faqsPage.home_Maintenance();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 33)
	@Feature("")
	@Description(".")
	public void Public_Charging() throws InterruptedException
	{
		waitForElementToBeVisible(faqsPage.Public_Charging);
		waitForElementToBeClickable(faqsPage.Public_Charging);
		faqsPage.public_Charging();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 34)
	@Feature("")
	@Description(".")
	public void Customer_Care_Number() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(faqsPage.Customer_Care_Number);
		waitForElementToBeClickable(faqsPage.Customer_Care_Number);
		faqsPage.customer_Care_Number();
		Thread.sleep(3000);
		robotclass();
	}

	@Test(description=".",priority = 35)
	@Feature("")
	@Description(".")
	public void Toll_Free_Number1() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(faqsPage.Toll_Free_Number1);
		waitForElementToBeClickable(faqsPage.Toll_Free_Number1);
		faqsPage.toll_Free_Number1();
		Thread.sleep(3000);
		robotclass();
	}

	//	@Test(description=".",priority = 33)
	//	@Feature("")
	//	@Description(".")
	//	public void Supernova_Email() throws InterruptedException
	//	{
	//		waitForElementToBeVisible(faqsPage.Supernova_Email);
	//		waitForElementToBeClickable(faqsPage.Supernova_Email);
	//		faqsPage.supernova_Email();
	//		Thread.sleep(3000);
	//	}

	@Test(description=".",priority = 36)
	@Feature("")
	@Description(".")
	public void Toll_Free_Number2() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(faqsPage.Toll_Free_Number2);
		waitForElementToBeClickable(faqsPage.Toll_Free_Number2);
		faqsPage.toll_Free_Number2();
		Thread.sleep(3000);
		robotclass();
	}

}
