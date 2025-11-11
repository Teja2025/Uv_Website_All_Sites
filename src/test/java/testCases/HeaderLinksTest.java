package testCases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.time.Duration;
import PageObjects.HeaderLinks;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class HeaderLinksTest  extends baseClass{

	HeaderLinks headerLinks;
	Object wait;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		headerLinks=new HeaderLinks(driver); 
	} 

	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void Vehicles() throws InterruptedException
	{
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Tesseract() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Tesseract);
		waitForElementToBeClickable(headerLinks.Tesseract);
		headerLinks.tesseract();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Shockwave() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Vehicles);
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.Shockwave);
		waitForElementToBeClickable(headerLinks.Shockwave);
		headerLinks.shockwave();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void  F77_Superstreet() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Vehicles);
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.F77_Superstreet);
		waitForElementToBeClickable(headerLinks.F77_Superstreet);
		headerLinks.f77_Superstreet();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void F77_Mach2() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Vehicles);
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.F77_Mach2);
		waitForElementToBeClickable(headerLinks.F77_Mach2);
		headerLinks.f77_Mach2();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Shockwave_Prebook() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Vehicles);
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.Shockwave_Prebook);
		waitForElementToBeClickable(headerLinks.Shockwave_Prebook);
		headerLinks.shockwave_Prebook();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);

	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Tesseract_Prebook() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Vehicles);
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.Tesseract_Prebook);
		waitForElementToBeClickable(headerLinks.Tesseract_Prebook);
		headerLinks.tesseract_Prebook();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);

	}


	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void F77_Mach2_Prebook() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Vehicles);
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.F77_Mach2_Prebook);
		waitForElementToBeClickable(headerLinks.F77_Mach2_Prebook);
		headerLinks.f77_Mach2_Prebook();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 8)
	@Feature("")
	@Description("")
	public void F77_Superstreet_Prebook() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Vehicles);
		waitForElementToBeClickable(headerLinks.Vehicles);
		headerLinks.vehicles();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.F77_Superstreet_Prebook);
		waitForElementToBeClickable(headerLinks.F77_Superstreet_Prebook);
		headerLinks.f77_Superstreet_Prebook();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);

	}

	@Test(description="",priority = 9)
	@Feature("")
	@Description("")
	public void Smart_Tech() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Smart_Tech);
		waitForElementToBeClickable(headerLinks.Smart_Tech);
		headerLinks.smart_Tech();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 10)
	@Feature("")
	@Description("")
	public void Uv_Racing() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Uv_Racing);
		waitForElementToBeClickable(headerLinks.Uv_Racing);
		headerLinks.uv_Racing();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 11)
	@Feature("")
	@Description("")
	public void Uv_Squadron() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Uv_Squadron);
		waitForElementToBeClickable(headerLinks.Uv_Squadron);
		headerLinks.uv_Squadron();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

//	@Test(description="",priority = 12)
//	@Feature("")
//	@Description("")
//	public void F99_Collectible() throws InterruptedException
//	{
//		waitForElementToBeVisible(headerLinks.F99_Collectible);
//		waitForElementToBeClickable(headerLinks.F99_Collectible);
//		parentToSwitch(	headerLinks.F99_Collectible);
//		Thread.sleep(3000);
//	}
	
	@Test(description="",priority = 12)
	@Feature("")
	@Description("")
	public void Shop()throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Shop);
		waitForElementToBeClickable(headerLinks.Shop);
		headerLinks.shop();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 13)
	@Feature("")
	@Description("")
	public void Uv_Airspace()throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Uv_Airspace);
		waitForElementToBeClickable(headerLinks.Uv_Airspace);
		parentToSwitch( headerLinks.Uv_Airspace);
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 14)
	@Feature("")
	@Description("")
	public void accessories()throws InterruptedException
	{
		headerLinks.shop();
		
		waitForElementToBeVisible(headerLinks.Accessories);
		waitForElementToBeClickable(headerLinks.Accessories);
		parentToSwitch( headerLinks.Accessories);
		Thread.sleep(3000);
	}
	

	@Test(description="",priority = 15)
	@Feature("")
	@Description("")
	public void Discover()throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Discover);
		waitForElementToBeClickable(headerLinks.Discover);
		headerLinks.discover();
		Thread.sleep(3000);
	}
	
	


	@Test(description="",priority = 16)
	@Feature("")
	@Description("")
	public void Locate_Us()throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Locate_Us);
		waitForElementToBeClickable(headerLinks. Locate_Us);
		headerLinks.locate_Us();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}


	@Test(description="",priority = 17)
	@Feature("")
	@Description("")
	public void Limited_Edition() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Discover);
		waitForElementToBeClickable(headerLinks.Discover);
		headerLinks.discover();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.Limited_Edition);
		waitForElementToBeClickable(headerLinks.Limited_Edition);
		headerLinks.limited_Edition();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}


	@Test(description="",priority = 18)
	@Feature("")
	@Description("")
	public void About_Us() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Discover);
		waitForElementToBeClickable(headerLinks.Discover);
		headerLinks.discover();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.About_Us);
		waitForElementToBeClickable(headerLinks.About_Us);
		headerLinks.about_Us();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 19)
	@Feature("")
	@Description("")
	public void Careers() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Discover);
		waitForElementToBeClickable(headerLinks.Discover);
		headerLinks.discover();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.Careers);
		waitForElementToBeClickable(headerLinks.Careers);
		headerLinks.careers();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 20)
	@Feature("")
	@Description("")
	public void Press() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Discover);
		waitForElementToBeClickable(headerLinks.Discover);
		headerLinks.discover();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.Press);
		waitForElementToBeClickable(headerLinks.Press);
		headerLinks.press();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 21)
	@Feature("")
	@Description("")
	public void Book_Test_Ride() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Book_Test_Ride);
		waitForElementToBeClickable(headerLinks.Book_Test_Ride);
		headerLinks.book_Test_Ride();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 22)
	@Feature("")
	@Description("")
	public void Configure() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Configure);
		waitForElementToBeClickable(headerLinks.Configure);
		headerLinks.configure();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}


	@Test(description="",priority = 23)
	@Feature("")
	@Description("")
	public void Country_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 24)
	@Feature("")
	@Description("")
	public void Nepal_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Nepal_Dropdown);
		waitForElementToBeClickable(headerLinks.Nepal_Dropdown);
		headerLinks.nepal_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 25)
	@Feature("")
	@Description("")
	public void India_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.India_Dropdown);
		waitForElementToBeClickable(headerLinks.India_Dropdown);
		headerLinks.india_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);

	}

	//			@Test(description="",priority = 27)
	//			@Feature("")
	//			@Description("")
	//			public void Turkiye_Dropdown() throws InterruptedException
	//			{
	//waitForElementToBeVisible(headerLinks.Country_Dropdown);
	//waitForElementToBeClickable(headerLinks.Country_Dropdown);
	//				headerLinks.country_Dropdown();
	//				Thread.sleep(3000);
	//waitForElementToBeVisible(headerLinks.Turkiye_Dropdown);
	// waitForElementToBeClickable(headerLinks.Turkiye_Dropdown);
	//				headerLinks.turkiye_Dropdown();
	//				Thread.sleep(3000);
	//	       	navigateback();
	//			}

	@Test(description="",priority = 26)
	@Feature("")
	@Description("")
	public void Germany_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Germany_Dropdown);
		waitForElementToBeClickable(headerLinks.Germany_Dropdown);
		headerLinks.germany_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 27)
	@Feature("")
	@Description("")
	public void Italy_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Italy_Dropdown);
		waitForElementToBeClickable(headerLinks.Italy_Dropdown);
		headerLinks.italy_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 28)
	@Feature("")
	@Description("")
	public void Netherlands_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Netherlands_Dropdown);
		waitForElementToBeClickable(headerLinks.Netherlands_Dropdown);
		headerLinks.netherlands_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 29)
	@Feature("")
	@Description("")
	public void Belgium_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Belgium_Dropdown);
		waitForElementToBeClickable(headerLinks.Belgium_Dropdown);
		headerLinks.belgium_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 30)
	@Feature("")
	@Description("")
	public void United_Kingdom_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.United_Kingdom_Dropdown);
		waitForElementToBeClickable(headerLinks.United_Kingdom_Dropdown);
		headerLinks.united_Kingdom_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 31)
	@Feature("")
	@Description("")
	public void Ireland_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Ireland_Dropdown);
		waitForElementToBeClickable(headerLinks.Ireland_Dropdown);
		headerLinks.ireland_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 32)
	@Feature("")
	@Description("")
	public void France_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.France_Dropdown);
		waitForElementToBeClickable(headerLinks.France_Dropdown);
		headerLinks.france_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 33)
	@Feature("")
	@Description("")
	public void Spain_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Spain_Dropdown);
		waitForElementToBeClickable(headerLinks.Spain_Dropdown);
		headerLinks.spain_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 34)
	@Feature("")
	@Description("")
	public void Portugal_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Portugal_Dropdown);
		waitForElementToBeClickable(headerLinks.Portugal_Dropdown);
		headerLinks.portugal_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 35)
	@Feature("")
	@Description("")
	public void Austria_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Austria_Dropdown);
		waitForElementToBeClickable(headerLinks.Austria_Dropdown);
		headerLinks.austria_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 36)
	@Feature("")
	@Description("")
	public void Luxembourg_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Luxembourg_Dropdown);
		waitForElementToBeClickable(headerLinks.Luxembourg_Dropdown);
		headerLinks.luxembourg_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 37)
	@Feature("")
	@Description("")
	public void Switzerland_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Switzerland_Dropdown);
		waitForElementToBeClickable(headerLinks.Switzerland_Dropdown);
		headerLinks.switzerland_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	

	@Test(description="",priority = 38)
	@Feature("")
	@Description("")
	public void Global_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Country_Dropdown);
		waitForElementToBeClickable(headerLinks.Country_Dropdown);
		headerLinks.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(headerLinks.Global_Dropdown);
		waitForElementToBeClickable(headerLinks.Global_Dropdown);
		headerLinks.global_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 39)
	@Feature("")
	@Description("")
	public void Sign_In() throws InterruptedException
	{
		waitForElementToBeVisible(headerLinks.Discover);
		waitForElementToBeClickable(headerLinks.Discover);
		headerLinks.discover();
		Thread.sleep(3000);
		waitForElementToBeVisible(headerLinks.Sign_In);
		waitForElementToBeClickable(headerLinks.Sign_In);
		headerLinks.sign_In();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

}
