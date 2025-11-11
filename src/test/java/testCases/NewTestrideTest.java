package testCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.NewTestridePage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class NewTestrideTest extends baseClass{
	NewTestridePage newTestridePage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/testride");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		newTestridePage=new NewTestridePage(driver);
	}

	
	// first flow*
	
	@Test(description="",priority=0)
	@Description("")
	@Feature("")
	public void Choose_State() throws InterruptedException {
		newTestridePage.choose_State();
		newTestridePage.karnataka();
	}

	@Test(description="",priority=1)
	@Description("")
	@Feature("")
	public void bengaluru_Indiranagar_Getdirection() throws InterruptedException {
		parentToSwitch(newTestridePage.Bengaluru_Indiranagar_Getdirection);
	}

	@Test(description="",priority=2)
	@Description("")
	@Feature("")
	public void  Bengaluru_Indiranagar_Radiobutton() throws InterruptedException {
		newTestridePage.bengaluru_Indiranagar_Radiobutton();
		Thread.sleep(3000);
	}

	@Test(description="",priority=3)
	@Description("")
	@Feature("")
	public void  Continue_Button() throws InterruptedException  {
		newTestridePage.continue_Button();
		Thread.sleep(3000);
	}

	@Test(description="",priority=4)
	@Description("")
	@Feature("")
	public void  Change() throws InterruptedException  {
		newTestridePage.change();
		Thread.sleep(4000);
	}

	@Test(description="",priority=5)
	@Description("")
	@Feature("")
	public void  Andra_pradesh() throws InterruptedException  {
		waitForElementToBeVisible(newTestridePage.Choose_State);
		waitForElementToBeClickable(newTestridePage.Choose_State);
		newTestridePage.choose_State();
		Thread.sleep(3000);
		newTestridePage.andhra_Pradesh();
		Thread.sleep(3000);
		parentToSwitch(newTestridePage.Visakhapatnam_Dwarakanagar_Getdirection);
		newTestridePage.visakhapatnam_Dwarakanagar_Radiobutton();
		newTestridePage.continue_Button();
	}
	
	@Test(description="",priority=6)
	@Description("")
	@Feature("")
	public void  Choose_Vehicles_Dropdown() throws InterruptedException  {
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=7)
	@Description("")
	@Feature("")
	public void  Select_vehicles() throws InterruptedException  {
		newTestridePage.f77_Mach2();
		Thread.sleep(1000);
		newTestridePage.f77_Superstreet();
		Thread.sleep(1000);
		newTestridePage.tesseract();
		Thread.sleep(1000);
		newTestridePage.shockwave();
		Thread.sleep(3000);
		waitForElementToBeVisible(newTestridePage.Choose_Vehicles_Dropdown);
		waitForElementToBeClickable(newTestridePage.Choose_Vehicles_Dropdown);
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(1000);
	}
	
	@Test(description="",priority=8)
	@Description("")
	@Feature("")
	public void  Close_F77_Mach2() throws InterruptedException  {
		newTestridePage.close_F77_Mach2();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=9)
	@Description("")
	@Feature("")
	public void  Name() throws InterruptedException  {
		newTestridePage.name("hgdi54657678");
		Thread.sleep(3000);
		newTestridePage.Name.clear();
		Thread.sleep(3000);
		newTestridePage.name("Testing");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=10)
	@Description("")
	@Feature("")
	public void  Mobile_Number() throws InterruptedException  {
		newTestridePage.mobile_Number("hgdi54657678");
		Thread.sleep(3000);
		newTestridePage.Mobile_Number.clear();
		Thread.sleep(3000);
		newTestridePage.mobile_Number("8152946392");
		Thread.sleep(3000);
	}

	@Test(description="",priority=11)
	@Description("")
	@Feature("")
	public void  Email() throws InterruptedException  {
		newTestridePage.email("gfjbkftgvgujb");
		Thread.sleep(3000);
		newTestridePage.Email.clear();
		Thread.sleep(3000);
		newTestridePage.email("tejashwini.c@ultraviolette.com");
		Thread.sleep(3000);
	}

	@Test(description="",priority=12)
	@Description("")
	@Feature("")
	public void  pincode() throws InterruptedException  {
		newTestridePage.pincode("567gfy");
		Thread.sleep(3000);
		newTestridePage.Pincode.clear();
		Thread.sleep(3000);
		newTestridePage.pincode("565656");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=13)
	@Description("")
	@Feature("")
	public void DatePicker() throws InterruptedException  {
		newTestridePage.datePicker();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=14)
	@Description("")
	@Feature("")
	public void Submitt_Button() throws InterruptedException  {
		newTestridePage.submitt_Button();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=15)
	@Description("")
	@Feature("")
	public void Add_To_Calendar() throws InterruptedException  {
		parentToSwitch(newTestridePage.Add_To_Calendar);
		Thread.sleep(3000);
		parentToSwitch(newTestridePage.Visakhapatnam_Dwarakanagar_Getdirection2);
		Thread.sleep(3000);
	}

	@Test(description="",priority=16)
	@Description("")
	@Feature("")
	public void Explore_Uv() throws InterruptedException  {
		newTestridePage.explore_Uv();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	
	
	
	
	// second flow* 
	
	
	@Test(description="",priority=17)
	@Description("")
	@Feature("")
	public void Second_Flow_Choose_State() throws InterruptedException {
		newTestridePage.choose_State();
		newTestridePage.karnataka();
	}

	@Test(description="",priority=18)
	@Description("")
	@Feature("")
	public void  Second_Flow_Bengaluru_Indiranagar_Radiobutton() throws InterruptedException {
		newTestridePage.bengaluru_Indiranagar_Radiobutton();
		Thread.sleep(3000);
	}

	@Test(description="",priority=19)
	@Description("")
	@Feature("")
	public void  Second_Flow_Continue_Button() throws InterruptedException  {
		newTestridePage.continue_Button();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=20)
	@Description("")
	@Feature("")
	public void  Home_Testride_Checkbox() throws InterruptedException  {
		newTestridePage.home_Testride_Checkbox();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=21)
	@Description("")
	@Feature("")
	public void  Home_Testride_Link() throws InterruptedException  {
		newTestridePage.home_Testride_Link();
		Thread.sleep(3000);
		newTestridePage.ok_Got_It_Button();
		Thread.sleep(3000);	
	}
	
	@Test(description="",priority=22)
	@Description("")
	@Feature("")
	public void  Testride_Info() throws InterruptedException  {
		newTestridePage.testride_Info();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=23)
	@Description("")
	@Feature("")
	public void  Second_Flow_Choose_Vehicles_Dropdown() throws InterruptedException  {
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=24)
	@Description("")
	@Feature("")
	public void  Second_Flow_Select_vehicles() throws InterruptedException  {
		
		newTestridePage.tesseract();
		Thread.sleep(1000);
		newTestridePage.shockwave();
		Thread.sleep(3000);
		waitForElementToBeVisible(newTestridePage.Choose_Vehicles_Dropdown);
		waitForElementToBeClickable(newTestridePage.Choose_Vehicles_Dropdown);
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(1000);
	}
	
	@Test(description="",priority=25)
	@Description("")
	@Feature("")
	public void  Prebook_Now_Link() throws InterruptedException  {
		newTestridePage.prebook_Now_Link();
		Thread.sleep(3000);
		navigateback();
	}
	
	
	
	
	
	
	// third flow*
	
	@Test(description="",priority=26)
	@Description("")
	@Feature("")
	public void Assam() throws InterruptedException  {
		waitForElementToBeVisible(newTestridePage.Choose_State);
		waitForElementToBeClickable(newTestridePage.Choose_State);
		newTestridePage.choose_State();
		Thread.sleep(3000);
		newTestridePage.assam();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=27)
	@Description("")
	@Feature("")
	public void Book_A_Call() throws InterruptedException  {
		newTestridePage.book_A_Call();
		Thread.sleep(3000);
		newTestridePage.change();
		Thread.sleep(4000);	
	}
	
	@Test(description="",priority=28)
	@Description("")
	@Feature("")
	public void Goa() throws InterruptedException  {
		waitForElementToBeVisible(newTestridePage.Choose_State);
		waitForElementToBeClickable(newTestridePage.Choose_State);
		newTestridePage.choose_State();
		Thread.sleep(3000);
		newTestridePage.goa();
		Thread.sleep(3000);
		newTestridePage.book_A_Call();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=29)
	@Description("")
	@Feature("")
	public void  Lets_Talk_Choose_Vehicles_Dropdown() throws InterruptedException  {
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=30)
	@Description("")
	@Feature("")
	public void  Lets_Talk_Select_vehicles() throws InterruptedException  {
		newTestridePage.f77_Mach2();
		Thread.sleep(1000);
		newTestridePage.f77_Superstreet();
		Thread.sleep(1000);
		newTestridePage.tesseract();
		Thread.sleep(1000);
		newTestridePage.shockwave();
		Thread.sleep(3000);
		waitForElementToBeVisible(newTestridePage.Choose_Vehicles_Dropdown);
		waitForElementToBeClickable(newTestridePage.Choose_Vehicles_Dropdown);
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(1000);
	}
	
	@Test(description="",priority=31)
	@Description("")
	@Feature("")
	public void  Lets_Talk_Close_F77_Mach2() throws InterruptedException  {
		newTestridePage.close_F77_Mach2();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=32)
	@Description("")
	@Feature("")
	public void  Lets_Talk_Name() throws InterruptedException  {
		newTestridePage.name("hgdi54657678");
		Thread.sleep(3000);
		newTestridePage.Name.clear();
		Thread.sleep(3000);
		newTestridePage.name("Testing");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=33)
	@Description("")
	@Feature("")
	public void  Lets_Talk_Mobile_Number() throws InterruptedException  {
		newTestridePage.mobile_Number("hgdi54657678");
		Thread.sleep(3000);
		newTestridePage.Mobile_Number.clear();
		Thread.sleep(3000);
		newTestridePage.mobile_Number("8152946392");
		Thread.sleep(3000);
	}

	@Test(description="",priority=34)
	@Description("")
	@Feature("")
	public void  Lets_Talk_Email() throws InterruptedException  {
		newTestridePage.email("gfjbkftgvgujb");
		Thread.sleep(3000);
		newTestridePage.Email.clear();
		Thread.sleep(3000);
		newTestridePage.email("tejashwini.c@ultraviolette.com");
		Thread.sleep(3000);
	}

	@Test(description="",priority=35)
	@Description("")
	@Feature("")
	public void  Lets_Talk_pincode() throws InterruptedException  {
		newTestridePage.pincode("567gfy");
		Thread.sleep(3000);
		newTestridePage.Pincode.clear();
		Thread.sleep(3000);
		newTestridePage.pincode("565656");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=36)
	@Description("")
	@Feature("")
	public void  Book_Button() throws InterruptedException  {
		newTestridePage.book_Button();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=37)
	@Description("")
	@Feature("")
	public void  Ok_Got_It_Button() throws InterruptedException  {
		newTestridePage.ok_Got_It_Button();
		Thread.sleep(3000);
		waitForElementToBeVisible(newTestridePage.Book_Test_Ride);
		waitForElementToBeClickable(newTestridePage.Book_Test_Ride);
		newTestridePage.book_Test_Ride();
		Thread.sleep(4000);
	}
	
	
	
	
	
	
	
	
	//Fourth flow*
	
	
	
	@Test(description="",priority=38)
	@Description("")
	@Feature("")
	public void Fourth_Assam() throws InterruptedException  {
		waitForElementToBeVisible(newTestridePage.Choose_State);
		waitForElementToBeClickable(newTestridePage.Choose_State);
		newTestridePage.choose_State();
		Thread.sleep(3000);
		newTestridePage.assam();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=39)
	@Description("")
	@Feature("")
	public void Fourth_Flow_Book_A_Call() throws InterruptedException  {
		newTestridePage.book_A_Call();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=40)
	@Description("")
	@Feature("")
	public void  Fourth_Flow_Testride_Info() throws InterruptedException  {
		newTestridePage.testride_Info();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=41)
	@Description("")
	@Feature("")
	public void  Fourth_Flow_Lets_Talk_Choose_Vehicles_Dropdown() throws InterruptedException  {
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=42)
	@Description("")
	@Feature("")
	public void  Fourth_Flow_Lets_Talk_Select_vehicles() throws InterruptedException  {
		newTestridePage.tesseract();
		Thread.sleep(1000);
		newTestridePage.shockwave();
		Thread.sleep(3000);
		waitForElementToBeVisible(newTestridePage.Choose_Vehicles_Dropdown);
		waitForElementToBeClickable(newTestridePage.Choose_Vehicles_Dropdown);
		newTestridePage.choose_Vehicles_Dropdown();
		Thread.sleep(1000);
	}
	
	@Test(description="",priority=43)
	@Description("")
	@Feature("")
	public void  Fourth_Flow_Lets_Talk_Close_Tesseract() throws InterruptedException  {
		newTestridePage.close_Tesseract();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority=44)
	@Description("")
	@Feature("")
	public void  Fourth_Flow_Prebook_Now_Link() throws InterruptedException  {
		newTestridePage.prebook_Now_Link();
		Thread.sleep(3000);
		navigateback();
	}	
	
}
