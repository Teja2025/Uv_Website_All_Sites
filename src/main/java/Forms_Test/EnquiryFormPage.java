package Forms_Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import SampleTest.basePage;

public class EnquiryFormPage extends basePage
{
	//constructor
	public EnquiryFormPage(WebDriver driver)
	{
		super(driver);
	}

	//locators

	public	@FindBy(id="react-select-3-placeholder")
	WebElement Select_One;

	public	@FindBy(xpath="//div[text()='F77']")
	WebElement F77;

	public	@FindBy(xpath="//div[text()='SELECT YOUR QUERY']")
	WebElement Select_Your_Query;
	
	public	@FindBy(xpath="//div[text()='Financing']")
	WebElement Financing;

	public	@FindBy(id="enteredFullName")
	WebElement Enter_Name;
	
	public	@FindBy(xpath="//div[text()='COUNTRY']")
	WebElement Country;
	
	public	@FindBy(xpath="//div[text()='INDIA']")
	WebElement India;
	
	public	@FindBy(xpath="//div[text()='STATE']")
	WebElement State;
	
	public	@FindBy(xpath="//div[text()='Karnataka']")
	WebElement Karnataka;
	
	public	@FindBy(id="enteredPincode")
	WebElement Enter_Postal_Code;

	public	@FindBy(id="phone-text")
	WebElement Enter_Phone_Number;

	public	@FindBy(id="enteredEmailId")
	WebElement Enter_Email_Id;

	public	@FindBy(xpath="//input[@type='checkbox']")
	WebElement Subscribe_CheckBox;

	public @FindBy(xpath="//div[text()='NEXT']")
	WebElement Next_Button;
	
	public	@FindBy(xpath="//div[text()='THANK YOU!']")
	WebElement ThankyouPage;


	//Action methods

	public void select_One()
	{
		Actions action = new Actions(driver);
		action.moveToElement(Select_One).click().sendKeys("F77").build().perform();
		F77.click(); 
	}

	public void select_Your_Query()
	{
		Actions action = new Actions(driver);
		action.moveToElement(Select_Your_Query).click().sendKeys("Financing").build().perform();
		Financing.click(); 
	}

	public void enter_Name(String name)
	{
		Enter_Name.sendKeys(name);
	}
	
	public void country()
	{
		Actions action = new Actions(driver);
		action.moveToElement(Country).click().sendKeys("INDIA").build().perform();
		India.click(); 
	}
	
	public void state()
	{
		Actions action = new Actions(driver);
		action.moveToElement(State).click().sendKeys("Karnataka").build().perform();
		Karnataka.click(); 
	}

	public void enter_Postal_Code(String postalcode)
	{
		Enter_Postal_Code.sendKeys(postalcode);
	}

	public void enter_Phone_Number(String phonenumber)
	{
		Enter_Phone_Number.sendKeys(phonenumber);
	}

	public void enter_Email_Id(String email)
	{
		Enter_Email_Id.sendKeys(email);
	}

	public void subscribe_CheckBox()
	{
		Subscribe_CheckBox.click();
	}

	public void next_Button()
	{
		Next_Button.click();
	}	
	
	public boolean thankyouPage()
	{
		try {
			return(ThankyouPage.isDisplayed());
		}
		catch(Exception e) {
			return false;
		}
	}
}

