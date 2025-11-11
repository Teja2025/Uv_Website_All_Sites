package PageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import baseClasses.basePage;

public class HeaderLinks extends basePage{

	//Constructor
	public HeaderLinks(WebDriver driver)
	{
		super(driver);
	}

	//Locators 
	public @FindBy(xpath="//p[text()='VEHICLES']")
	WebElement Vehicles;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[1]/div[1]/img")
	WebElement Tesseract;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[1]/div[1]/div[2]/div[2]")
	WebElement Tesseract_Prebook;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[2]/div[1]/img")
	WebElement Shockwave;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[2]/div[1]/div[2]/div[2]")
	WebElement Shockwave_Prebook;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[3]/div[1]/img")
	WebElement F77_Superstreet;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[3]/div[1]/div[2]/div[2]")
	WebElement  F77_Superstreet_Prebook;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[4]/div[1]/img")
	WebElement F77_Mach2;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[1]/header/div[1]/div/section[2]/div[1]/div/div[2]/div[4]/div[1]/div[2]/div[2]")
	WebElement F77_Mach2_Prebook;

	public @FindBy(xpath="//p[text()='Smart Tech']")
	WebElement Smart_Tech;

	public @FindBy(xpath="//p[text()='UV Racing']")
	WebElement Uv_Racing;

	public @FindBy(xpath="//p[text()='UV Squadron']")
	WebElement Uv_Squadron;

//	public @FindBy(xpath="//P[text()='F99 COLLECTIBLE']")
//	WebElement F99_Collectible;
	
	public @FindBy(xpath="//P[text()='SHOP']")
	WebElement Shop;
	
	public @FindBy(xpath="//a[text()='UV Airspace']")
	WebElement Uv_Airspace;
	
	public @FindBy(xpath="//a[text()='Accessories']")
	WebElement Accessories;

	public @FindBy(xpath="//P[text()='DISCOVER']")
	WebElement Discover;

	public @FindBy(xpath="//a[text()='Locate Us']")
	WebElement Locate_Us;

	public @FindBy(xpath="(//a[text()='Limited Edition'])[1]")
	WebElement Limited_Edition;

	public @FindBy(xpath="(//a[text()='About Us'])[1]")
	WebElement About_Us;

	public @FindBy(xpath="(//a[text()='Careers'])[1]")
	WebElement Careers;

	public @FindBy(xpath="(//a[text()='Press'])[1]")
	WebElement Press;

	public @FindBy(xpath="(//a[text()='Sign In'])[1]")
	WebElement Sign_In;

	public @FindBy(xpath="//a[text()='BOOK TEST RIDE']")
	WebElement Book_Test_Ride;

	public @FindBy(xpath="//h1[text()='CONFIGURE']")
	WebElement Configure;

	public @FindBy(id="headlessui-menu-button-:r2:")
	WebElement Country_Dropdown;

	public @FindBy(xpath="//h2[text()='INDIA']")
	WebElement India_Dropdown;

	public @FindBy(xpath="//h2[text()='NEPAL']")
	WebElement Nepal_Dropdown;

	public @FindBy(xpath="//h2[text()='TÜRKIYE']")
	WebElement Turkiye_Dropdown;

	public @FindBy(xpath="//h2[text()='GERMANY']")
	WebElement Germany_Dropdown;

	public @FindBy(xpath="//h2[text()='ITALY']")
	WebElement Italy_Dropdown;

	public @FindBy(xpath="//h2[text()='Netherlands']")
	WebElement Netherlands_Dropdown;

	public @FindBy(xpath="//h2[text()='Belgium']")
	WebElement Belgium_Dropdown;

	public @FindBy(xpath="//h2[text()='United Kingdom']")
	WebElement United_Kingdom_Dropdown;

	public @FindBy(xpath="//h2[text()='Ireland']")
	WebElement Ireland_Dropdown;
	
	public @FindBy(xpath="//h2[text()='France']")
	WebElement France_Dropdown;
	
	public @FindBy(xpath="//h2[text()='Spain']")
	WebElement Spain_Dropdown;
	
	public @FindBy(xpath="//h2[text()='Portugal']")
	WebElement Portugal_Dropdown;
	
	public @FindBy(xpath="//h2[text()='Austria']")
	WebElement Austria_Dropdown;
	
	public @FindBy(xpath="//h2[text()='Luxembourg']")
	WebElement Luxembourg_Dropdown;
	
	public @FindBy(xpath="//h2[text()='Switzerland']")
	WebElement Switzerland_Dropdown;

	public @FindBy(xpath="//h2[text()='Global']")
	WebElement Global_Dropdown;


	//Action methods
	public void vehicles()
	{
		Vehicles.click();
	}

	public void tesseract()
	{
		Tesseract.click();
	}

	public void tesseract_Prebook()
	{
		Tesseract_Prebook.click();
	}

	public void  shockwave()
	{
		Shockwave.click();
	}

	public void  shockwave_Prebook()
	{
		Shockwave_Prebook.click();
	}

	public void  f77_Superstreet()
	{
		F77_Superstreet.click();
	}

	public void  f77_Superstreet_Prebook()
	{
		F77_Superstreet_Prebook.click();
	}

	public void  f77_Mach2()
	{
		F77_Mach2.click();
	}

	public void f77_Mach2_Prebook()
	{
		F77_Mach2_Prebook.click();
	}

	public void smart_Tech()
	{
		Smart_Tech.click();
	}

	public void uv_Racing()
	{
		Uv_Racing.click();
	}

	public void uv_Squadron()
	{
		Uv_Squadron.click();
	}

//	public void f99_Collectible()
//	{
//		F99_Collectible.click();
//	}
	
	public void shop()
	{
		Shop.click();
	}
	
	public void uv_Airspace()
	{
		Uv_Airspace.click();
	}
	
	public void accessories()
	{
		Accessories.click();
	}

	public void discover()
	{
		Discover.click();
	}

	public void locate_Us()
	{
		Locate_Us.click();
	}

	public void  limited_Edition()
	{
		Limited_Edition.click();
	}

	public void about_Us()
	{
		About_Us.click();
	}

	public void careers()
	{
		Careers.click();
	}

	public void press()
	{
		Press.click();
	}

	public void sign_In()
	{
		Sign_In.click();
	}

	public void book_Test_Ride()
	{
		Book_Test_Ride.click();
	}

	public void configure()
	{
		Configure.click();
	}

	public void country_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Country_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void india_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(India_Dropdown).click().perform();
		Thread.sleep(3000);
		
	}

	public void nepal_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Nepal_Dropdown).click().perform();
		Thread.sleep(3000);
	
	}

	public void turkiye_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Turkiye_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void germany_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Germany_Dropdown).click().perform();
		Thread.sleep(3000);
		
	}

	public void italy_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Italy_Dropdown).click().perform();
		Thread.sleep(3000);
	
	}

	public void netherlands_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Netherlands_Dropdown).click().perform();
		Thread.sleep(3000);
		
	}

	public void belgium_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Belgium_Dropdown).click().perform();
		Thread.sleep(3000);
		
	}

	public void united_Kingdom_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(United_Kingdom_Dropdown).click().perform();
		Thread.sleep(3000);
	
	}

	public void ireland_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Ireland_Dropdown).click().perform();
		Thread.sleep(3000);
	}
	
	public void france_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(France_Dropdown).click().perform();
		Thread.sleep(3000);	
	}
	
	public void spain_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Spain_Dropdown).click().perform();
		Thread.sleep(3000);
	}
	
	public void portugal_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Portugal_Dropdown).click().perform();
		Thread.sleep(3000);
	}
	
	public void austria_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Austria_Dropdown).click().perform();
		Thread.sleep(3000);
	}
	
	public void luxembourg_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Luxembourg_Dropdown).click().perform();
		Thread.sleep(3000);
	}
	
	public void switzerland_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Switzerland_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void global_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Global_Dropdown).click().perform();
		Thread.sleep(3000);	
	}

}
