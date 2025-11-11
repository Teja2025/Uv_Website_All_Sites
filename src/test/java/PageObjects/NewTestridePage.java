package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class NewTestridePage extends basePage {
	
public NewTestridePage(WebDriver driver)
{
	super(driver);
}

public @FindBy(xpath="//*[@id=\"dropdown_inputField\"]/div/div[1]")
WebElement Choose_State;

public @FindBy(xpath="//div[text()='KARNATAKA']")
WebElement Karnataka;

public @FindBy(xpath="//div[text()='ANDHRA PRADESH']")
WebElement Andhra_Pradesh;

public @FindBy(xpath="//div[text()='ASSAM']")
WebElement Assam;

public @FindBy(xpath="//div[text()='GOA']")
WebElement Goa;

public @FindBy(xpath="//*[@id=\"form\"]/div[1]/div[2]/div[2]/label[1]/div[5]/a/div[1]")
WebElement Bengaluru_Indiranagar_Getdirection;

public @FindBy(xpath="//*[@id=\"form\"]/div[1]/div[2]/div[2]/label/div[4]/a/div[1]")
WebElement Visakhapatnam_Dwarakanagar_Getdirection;

public @FindBy(xpath="//*[@id=\"form\"]/div[1]/div[2]/div[2]/label[1]/input")
WebElement Bengaluru_Indiranagar_Radiobutton;

public @FindBy(xpath="//*[@id=\"form\"]/div[1]/div[2]/div[2]/label/input")
WebElement Visakhapatnam_Dwarakanagar_Radiobutton;

public @FindBy(xpath="//*[@id=\"TestrideNextButton\"]/div/button")
WebElement Continue_Button;

public @FindBy(xpath="//div[text()='Change']")
WebElement Change;

public @FindBy(xpath="(//div[@class='relative w-full mt-2'])[1]")
WebElement Choose_Vehicles_Dropdown;

public @FindBy(xpath="//span[text()='F77 MACH 2']")
WebElement F77_Mach2;

public @FindBy(xpath="//span[text()='F77 SUPERSTREET']")
WebElement F77_Superstreet;

public @FindBy(xpath="//span[text()='TESSERACT']")
WebElement Tesseract;

public @FindBy(xpath="//span[text()='SHOCKWAVE']")
WebElement Shockwave;

public @FindBy(xpath="(//*[name()='svg'][@class='text-[#ED1C24] w-[18px] h-[18px] cursor-pointer'])[1]")
WebElement Close_F77_Mach2;

public @FindBy(xpath="(//*[name()='svg'][@stroke='currentColor'])[3]")
WebElement Close_Tesseract;

public @FindBy(id="enteredFirstName")
WebElement Name;

public @FindBy(id="phone-text")
WebElement Mobile_Number;

public @FindBy(id="enteredEmailId")
WebElement Email;

public @FindBy(id="enteredPIN")
WebElement Pincode;

public @FindBy(id="enteredDate")
WebElement DatePicker;

public @FindBy(xpath="//div[text()='SUBMIT']")
WebElement Submitt_Button;

public @FindBy(xpath="//a[text()='Add to calendar']")
WebElement Add_To_Calendar;

public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div/a")
WebElement Visakhapatnam_Dwarakanagar_Getdirection2;

public @FindBy(xpath="//a[text()='Explore UV']")
WebElement Explore_Uv;

public @FindBy(xpath="//input[@name='hometestridecheckbox']")
WebElement Home_Testride_Checkbox;

public @FindBy(xpath="//span[text()='Home Test Ride']")
WebElement Home_Testride_Link;

public @FindBy(xpath="//div[@class='relative group cursor-pointer']")
WebElement Testride_Info;

public @FindBy(xpath="//span[text()='Pre-Book now']")
WebElement Prebook_Now_Link;

public @FindBy(xpath="//button[text()='Book a call']")
WebElement Book_A_Call;

public @FindBy(xpath="(//div[text()='BOOK'])[3]")
WebElement Book_Button;

public @FindBy(xpath="//button[text()='OK GOT IT!']")
WebElement Ok_Got_It_Button;

public @FindBy(xpath="//h1[text()='BOOK A TEST RIDE']")
WebElement Book_Test_Ride;


public void choose_State() throws InterruptedException {
	Actions act = new Actions(driver);
	act.moveToElement(Choose_State).click().build().perform();
	Thread.sleep(3000);
}

public void karnataka() {
	Karnataka.click();
}

public void andhra_Pradesh() {
	Andhra_Pradesh.click();
}

public void assam() {
	Assam.click();
}

public void goa() {
	Goa.click();
}

public void bengaluru_Indiranagar_Radiobutton() {
	Bengaluru_Indiranagar_Radiobutton.click();
}

public void visakhapatnam_Dwarakanagar_Radiobutton() {
	Visakhapatnam_Dwarakanagar_Radiobutton.click();
}

public void continue_Button() {
	Continue_Button.click();
}

public void change() {
	 Change.click();
}

public void choose_Vehicles_Dropdown() throws InterruptedException {
	Actions act = new Actions(driver);
	act.moveToElement(Choose_Vehicles_Dropdown).click().build().perform();
	Thread.sleep(3000);
}

public void f77_Mach2() {
	F77_Mach2.click();
}

public void f77_Superstreet() {
	F77_Superstreet.click();
}

public void tesseract() {
	Tesseract.click();
}

public void shockwave() {
	Shockwave.click();
}

public void close_F77_Mach2() {
	Close_F77_Mach2.click();
}

public void close_Tesseract() {
	Close_Tesseract.click();
}

public void name(String name) {
	Name.sendKeys(name);
}

public void mobile_Number(String mobilenumber) {
	Mobile_Number.sendKeys(mobilenumber);
}

public void email(String email) {
	Email.sendKeys(email);
}

public void pincode(String pincode) {
	Pincode.sendKeys(pincode);
}

public void datePicker() {
	DatePicker.click();
}

public void submitt_Button() {
	Submitt_Button.click();
}

public void explore_Uv() {
	Explore_Uv.click();
}

public void home_Testride_Checkbox() {
	Home_Testride_Checkbox.click();
}

public void home_Testride_Link() {
	Home_Testride_Link.click();
}

public void testride_Info() throws InterruptedException {
	Actions act = new Actions(driver);
	act.moveToElement(Testride_Info).build().perform();
	Thread.sleep(3000);
}

public void prebook_Now_Link() {
	Prebook_Now_Link.click();
}

public void book_A_Call() {
	Book_A_Call.click();
}

public void book_Button() {
	Book_Button.click();
}

public void ok_Got_It_Button() {
	Ok_Got_It_Button.click();
}

public void book_Test_Ride() {
	Book_Test_Ride.click();
}

}
