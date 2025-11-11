package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class LocateUsPage extends basePage{

	//constructor
	public LocateUsPage(WebDriver driver)
	{
		super(driver);
	}


	//Locators
	public	@FindBy(xpath="//a[text()='08047360244']")
	WebElement Bengaluru_Contact; 

	public	@FindBy(xpath="//a[text()='020-48555442']")
	WebElement Pune_Contact; 

	public @FindBy(xpath="//a[text()='049-542-63232']")
	WebElement Kochi_Contact; 

	public @FindBy(xpath="//a[text()='079-491-23123']")
	WebElement Ahmedabad_Contact; 

	public @FindBy(xpath="//a[text()='040-491-70702']")
	WebElement Hyderabad_Contact; 

	public @FindBy(xpath="//a[text()='040-491-70090']")
	WebElement Visakhapatnam_Contact; 

	public @FindBy(xpath="//a[text()='080-470-95575']")
	WebElement Mangaluru_Contact; 

	public @FindBy(xpath="//a[text()='044-401-14406']")
	WebElement Chennai_Contact; 

	public @FindBy(xpath="//a[text()='022-489-65656']")
	WebElement Mumbai_Contact; 

	public @FindBy(xpath="//a[text()='011-431-48440']")
	WebElement Delhi_Contact; 

	public @FindBy(xpath="//a[text()='044-401-15116']")
	WebElement Coimbatore_Contact; 
	
	public @FindBy(xpath="//a[text()='011-400-36466']")
	WebElement Patna_Contact;
	
	public @FindBy(xpath="//a[text()='079-491-221336']")
	WebElement Surat_Contact;
	

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[1]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Bangaluru_Getdirection; 

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[2]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Pune_Getdirection; 

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[3]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Kochi_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[4]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Ahmedabad_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[5]/div[4]/div[2]/div/div/a[1]/div")
	WebElement Hydarabad_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[6]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Visakhapatnam_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[7]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Mangaluru_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[8]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Chennai_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[9]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Mumbai_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[10]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Delhi_Getdirection; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[11]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Coibatore_Getdirection; 
	
	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[12]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Patna_Getdirection; 
	
	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[13]/div[4]/div[2]/div/div/a[1]/div/h1")
	WebElement Surat_Getdirection; 



	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[1]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Bangaluru_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[2]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Pune_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[3]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Kochi_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[4]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Ahmedabad_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[5]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Hydarabad_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[6]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Visakhapatnam_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[7]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Mangaluru_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[8]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement  Chennai_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[9]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Mumbai_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[10]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Delhi_TestRide; 

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[11]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Coibatore_TestRide; 
	
	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[12]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Patna_TestRide; 
	
	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div/div/div[13]/div[4]/div[2]/div/div/a[2]/div/h1")
	WebElement Surat_TestRide; 


	//Action Method
	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("ultraviolette.com/location"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}
	
	// Action Methods for "Get direction link"

	public void bangaluru()
	{

		Bangaluru_Getdirection.click();
	}

	public void pune()
	{
		Pune_Getdirection.click();
	}

	public void kochi()
	{
		Kochi_Getdirection.click();
	}

	public void ahmedabad()
	{
		Ahmedabad_Getdirection.click();
	}

	public void hydarabad()
	{
		Hydarabad_Getdirection.click();
	}

	public void visakhapatnam()
	{
		Visakhapatnam_Getdirection.click();
	}

	public void mangaluru()
	{
		Mangaluru_Getdirection.click();
	}

	public void chennai()
	{
		Chennai_Getdirection.click();
	}

	public void mumbai()
	{
		Mumbai_Getdirection.click();
	}

	public void delhi()
	{
		Delhi_Getdirection.click();
	}

	public void coibatore()
	{
		Coibatore_Getdirection.click();
	}

	
	
	
	
	//Action Methods for "Test ride link"

	public void bangaluruTestride()
	{
		Bangaluru_TestRide.click();
	}

	public void puneTestride()
	{
		Pune_TestRide.click();
	}

	public void kochiTestride()
	{
		Kochi_TestRide.click();
	}

	public void ahmedabadTestride()
	{
		Ahmedabad_TestRide.click();
	}

	public void hydarabadTestride()
	{
		Hydarabad_TestRide.click();
	}

	public void visakhapatnamTestride()
	{
		Visakhapatnam_TestRide.click();
	}

	public void mangaluruTestride()
	{
		Mangaluru_TestRide.click();
	}

	public void chennaiTestride()
	{
		Chennai_TestRide.click();
	}

	public void mumbaiTestride()
	{
		Mumbai_TestRide.click();
	}

	public void delhiTestride()
	{
		Delhi_TestRide.click();
	}

	public void coibatoreTestride()
	{
		Coibatore_TestRide.click();
	}
	
	public void patnaTestride()
	{
		Patna_TestRide.click();
	}   
	
	public void suratTestride()
	{
		Surat_TestRide.click();
	}  
	
	
	
	
	
	
	

	//Action Methods for "Contact"

	public void bengaluruContact()
	{
		Bengaluru_Contact.click();
	}

	public void puneContact()
	{
		Pune_Contact.click();
	}

	public void kochiContact()
	{
		Kochi_Contact.click();
	}

	public void ahmedabadContact()
	{
		Ahmedabad_Contact.click();
	}

	public void hyderabadContact()
	{
		Hyderabad_Contact.click();
	}

	public void visakhapatnamContact()
	{
		Visakhapatnam_Contact.click();
	}

	public void mangaluruContact()
	{
		Mangaluru_Contact.click();
	}

	public void chennaiContact()
	{
		Chennai_Contact.click();
	}

	public void mumbaiContact()
	{
		Mumbai_Contact.click();
	}

	public void delhiContact()
	{
		Delhi_Contact.click();
	}

	public void coimbatoreContact()
	{
		Coimbatore_Contact.click();
	}    
	 
}
