package testCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.F99enquiry;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class F99enquiryTest extends baseClass {
	F99enquiry f99enquiry;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/f99/enquiry");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		f99enquiry=new F99enquiry(driver); 
	} 


	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void Full_Name() throws InterruptedException
	{
		waitForElementToBeClickable(f99enquiry.Full_Name);
		f99enquiry.full_Name("T654756");
		Thread.sleep(3000);
		f99enquiry.Full_Name.clear();
		Thread.sleep(3000);
		f99enquiry.full_Name("Testing");
	}

	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Country() throws InterruptedException
	{
		waitForElementToBeClickable(f99enquiry.Country);
		f99enquiry.country();
		Thread.sleep(3000);

	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void mobile_Number() throws InterruptedException
	{
		waitForElementToBeClickable(f99enquiry.Mobile_Number);
		f99enquiry.mobile_Number("666666666666666666");
		Thread.sleep(3000);
		f99enquiry.Mobile_Number.clear();
		Thread.sleep(3000);
		f99enquiry.mobile_Number("8152946391");
		Thread.sleep(3000);
	}

	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Email() throws InterruptedException
	{
		waitForElementToBeClickable(f99enquiry.Email);
		f99enquiry.email("fctrfv.com");
		f99enquiry.Email.clear();
		Thread.sleep(3000);
		f99enquiry.email("tejashwini.c@ultraviolette.com");
		Thread.sleep(3000);
	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void next() throws InterruptedException
	{
		waitForElementToBeClickable(f99enquiry.Next);
		f99enquiry.next();
	}
}
