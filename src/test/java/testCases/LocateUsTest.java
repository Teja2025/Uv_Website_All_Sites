package testCases;                                       //As expected..............
import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.LocateUsPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
@Epic("LocateUs Page")

public class LocateUsTest extends baseClass
{

	LocateUsPage locateUsPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/location");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		locateUsPage=new LocateUsPage(driver); 
	}  

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		locateUsPage.pageTitle();
	}

	@Test(description="The Bangaluru 'Get Directions' link is clickable and successfully navigates to the Bangaluru Uvhangar location.",priority = 1)
	@Feature("Bangaluru 'Get Directions' link")
	@Description("The Bangaluru 'Get Directions' link is clickable and successfully navigates to the Bangaluru Uvhangar location.")
	public void BangaluruGetDirection() throws InterruptedException
	{
		parentToSwitch(locateUsPage.Bangaluru_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Bangaluru address).",priority = 2)
	@Feature("'test ride' link (Bangaluru address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Bangaluru address).")
	public void BangaluruTestride() throws InterruptedException
	{
		locateUsPage.bangaluruTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}

	@Test(description="The Pune 'Get Directions' link is clickable and successfully navigates to the Pune Uvhangar location.",priority = 3)
	@Feature("Pune 'Get Directions' link")
	@Description("The Pune 'Get Directions' link is clickable and successfully navigates to the Pune Uvhangar location.")
	public void PuneGetDirection() throws InterruptedException
	{
		parentToSwitch(locateUsPage.Pune_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Pune address).",priority = 4)
	@Feature("'test ride' link (Pune address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Pune address).")
	public void PuneTestride() throws InterruptedException
	{
		locateUsPage.puneTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}


	@Test(description="The Kochi 'Get Directions' link is clickable and successfully navigates to the Kochi Uvhangar location.",priority = 5)
	@Feature("Kochi 'Get Directions' link")
	@Description("The Kochi 'Get Directions' link is clickable and successfully navigates to the Kochi Uvhangar location.")
	public void KochiGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Kochi_Getdirection);
		parentToSwitch(locateUsPage.Kochi_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Kochi address).",priority = 6)
	@Feature("'test ride' link (Kochi address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Kochi address).")
	public void KochiTestride() throws InterruptedException
	{
		scrollToElement(locateUsPage.Kochi_Getdirection);
		locateUsPage.kochiTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}


	@Test(description="The Hydarabad 'Get Directions' link is clickable and successfully navigates to the Hydarabad Uvhangar location.",priority = 7)
	@Feature("Hydarabad 'Get Directions' link")
	@Description("The Hydarabad 'Get Directions' link is clickable and successfully navigates to the Hydarabad Uvhangar location.")
	public void HydarabadGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Hydarabad_Getdirection);
		parentToSwitch(locateUsPage.Hydarabad_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Hydarabad address).",priority = 8)
	@Feature("'test ride' link (Hydarabad address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Hydarabad address).")
	public void HydarabadTestride() throws InterruptedException
	{
		scrollToElement(locateUsPage.Hydarabad_TestRide); 
		locateUsPage.hydarabadTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}

	@Test(description="The  Visakhapatnam 'Get Directions' link is clickable and successfully navigates to the Visakhapatnam Uvhangar location.",priority = 9)
	@Feature("Visakhapatnam 'Get Directions' link")
	@Description("The  Visakhapatnam 'Get Directions' link is clickable and successfully navigates to the Visakhapatnam Uvhangar location.")
	public void VisakhapatnamGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Visakhapatnam_Getdirection);
		parentToSwitch(locateUsPage.Visakhapatnam_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Visakhapatnam address).",priority = 10)
	@Feature("'test ride' link (Visakhapatnam address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Visakhapatnam address).")
	public void VisakhapatnamTestride() throws InterruptedException
	{
		locateUsPage.visakhapatnamTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);

	}

	@Test(description="The Mangaluru 'Get Directions' link is clickable and successfully navigates to the Mangaluru Uvhangar location.",priority = 11)
	@Feature("Mangaluru 'Get Directions' link")
	@Description("The Mangaluru 'Get Directions' link is clickable and successfully navigates to the Mangaluru Uvhangar location.")
	public void MangaluruGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Mangaluru_Getdirection);
		parentToSwitch(locateUsPage.Mangaluru_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Mangaluru address).",priority = 12)
	@Feature("'test ride' link (Mangaluru address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Mangaluru address).")
	public void MangaluruTestride() throws InterruptedException
	{
		locateUsPage.mangaluruTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);

	}

	@Test(description="The Chennai 'Get Directions' link is clickable and successfully navigates to the Chennai Uvhangar location.",priority = 13)
	@Feature("Chennai 'Get Directions' link")
	@Description("The Chennai 'Get Directions' link is clickable and successfully navigates to the Chennai Uvhangar location.")
	public void ChennaiGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Chennai_Getdirection);
		parentToSwitch(locateUsPage.Chennai_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Chennai address).",priority = 14)
	@Feature("'test ride' link (Chennai address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Chennai address).")
	public void ChennaiTestride() throws InterruptedException
	{
		locateUsPage.chennaiTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);

	}


	@Test(description="The Mumbai 'Get Directions' link is clickable and successfully navigates to the Mumbai Uvhangar location.",priority = 15)
	@Feature("Mumbai 'Get Directions' link")
	@Description("The Mumbai 'Get Directions' link is clickable and successfully navigates to the Mumbai Uvhangar location.")
	public void MumbaiGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Mumbai_Getdirection);
		parentToSwitch(locateUsPage.Mumbai_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Mumbai address).",priority = 16)
	@Feature("'test ride' link (Mumbai address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Mumbai address).")
	public void MumbaiTestride() throws InterruptedException
	{
		locateUsPage.mumbaiTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}

	@Test(description="The Delhi 'Get Directions' link is clickable and successfully navigates to the Delhi Uvhangar location.",priority = 17)
	@Feature("Delhi 'Get Directions' link")
	@Description("The Delhi 'Get Directions' link is clickable and successfully navigates to the Delhi Uvhangar location.")
	public void DelhiGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Delhi_Getdirection);
		parentToSwitch(locateUsPage.Delhi_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Delhi address).",priority = 18)
	@Feature("'test ride' link (Delhi address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Delhi address).")
	public void DelhiTestride() throws InterruptedException
	{
		locateUsPage.delhiTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);

	}

	@Test(description="The Coibatore 'Get Directions' link is clickable and successfully navigates to the Coibatore Uvhangar location.",priority = 19)
	@Feature("Coibatore 'Get Directions' link")
	@Description("The Coibatore 'Get Directions' link is clickable and successfully navigates to the Coibatore Uvhangar location.")
	public void CoibatoreGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Coibatore_Getdirection);
		parentToSwitch(locateUsPage.Coibatore_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Coibatore address).",priority = 20)
	@Feature("'test ride' link (Coibatore address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Coibatore address).")
	public void CoibatoreTestride() throws InterruptedException
	{
		locateUsPage.coibatoreTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}

	@Test(description="The Patna 'Get Directions' link is clickable and successfully navigates to the Patna Uvhangar location.",priority = 21)
	@Feature("Patna 'Get Directions' link")
	@Description("The Patna 'Get Directions' link is clickable and successfully navigates to the Patna Uvhangar location.")
	public void PatnaGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Patna_Getdirection);
		parentToSwitch(locateUsPage.Patna_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Patna address).",priority = 22)
	@Feature("'test ride' link (Patna address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Patna address).")
	public void PatnaTestride() throws InterruptedException
	{
		locateUsPage.patnaTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}

	@Test(description="The Surat 'Get Directions' link is clickable and successfully navigates to the Surat Uvhangar location.",priority = 23)
	@Feature("Surat 'Get Directions' link")
	@Description("The Surat 'Get Directions' link is clickable and successfully navigates to the Surat Uvhangar location.")
	public void SuratGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Surat_Getdirection);
		parentToSwitch(locateUsPage.Surat_Getdirection);
		Thread.sleep(2000);
	}


	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Surat address).",priority = 24)
	@Feature("'test ride' link (Surat address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Surat address).")
	public void SuratTestride() throws InterruptedException
	{
		locateUsPage.suratTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}

	@Test(description="The Ahmedabad 'Get Directions' link is clickable and successfully navigates to the Ahmedabad Uvhangar location.",priority = 25)
	@Feature("Ahmedabad 'Get Directions' link")
	@Description("The Ahmedabad 'Get Directions' link is clickable and successfully navigates to the Ahmedabad Uvhangar location.")
	public void AhmedabadGetDirection() throws InterruptedException
	{
		scrollToElement(locateUsPage.Ahmedabad_Getdirection);
		parentToSwitch(locateUsPage.Ahmedabad_Getdirection);
		Thread.sleep(2000);
	}

	@Test(description="The 'test ride' link is clickable and successfully navigates to the test ride page (Ahmedabad address).",priority = 26)
	@Feature("'test ride' link (Ahmedabad address)")
	@Description("The 'test ride' link is clickable and successfully navigates to the test ride page (Ahmedabad address).")
	public void AhmedabadTestride() throws InterruptedException
	{
		locateUsPage.ahmedabadTestride();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);
	}

}