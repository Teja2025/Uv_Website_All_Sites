package testCases;                        //All Elements are completed and As expected.
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.SmarttechPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
@Epic("Smarttech Page")

public class SmarttechTest extends baseClass {

	SmarttechPage smarttechPage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/smarttech");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		smarttechPage=new SmarttechPage(driver); 

	}  
	
	 @Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	    @Feature("PageTitle")
	    @Description("The actual page title perfectly matches the expected page title.")
	    public void PageTitle()
	    {
		 smarttechPage.pageTitle();
	    }

	@Test(description="The Violette AI Video Mute Button is clickable,allowing users to mute and unmute audio.",priority=1)
	@Feature("Introducing Violette AI Video Mute Button")
	@Description("The Violette AI Video Mute Button is clickable, allowing users to effortlessly mute and unmute audio")
	public void IntroducingUltravioletteVideoMuteButton() throws InterruptedException
	{ 
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,1500)");
		Thread.sleep(3000); 
		smarttechPage.introducingUltravioletteVideoMuteButton();
		Thread.sleep(2000);
	}

	@Test(description="The Movement And FallAlert Text Button is clickable, and after clicking, the relevant video plays.",priority=2)
	@Feature("Movement And FallAlert Text Button")
	@Description("The Movement And FallAlert Text Button is clickable, and after clicking, the relevant video plays.")
	public void MovementAndFallalert()throws InterruptedException
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(1500,2500)");
		smarttechPage.movementAndFallalert();
		Thread.sleep(2000);
	}

	@Test(description="The Towing Alert Text Button is clickable, and after clicking, the relevant video plays.",priority=3)
	@Feature("Towing Alert Text Button")
	@Description("The Towing Alert Text Button is clickable, and after clicking, the relevant video plays.")
	public void TowingAlert() throws InterruptedException
	{
		smarttechPage.towingAlert() ;
		Thread.sleep(2000);
	}

	
	@Test(description="The Uvdsc Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears",priority=4)
	@Feature("Uvdsc Video Play Button")
	@Description("The Uvdsc Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears.")
	public void UvdscVideoPlayButton() throws InterruptedException
	{
		smarttechPage.uvdscVideoPlayButton();
		Thread.sleep(2000);
	}

	@Test(description="The Traction Control Video play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears",priority=5)
	@Feature("Traction Control Video play Button")
	@Description("The Traction Control Video play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears")
	public void TractionControlPlayButton() throws InterruptedException
	{
		smarttechPage.tractionControlPlayButton();
		Thread.sleep(2000);
		smarttechPage.inflightSafetyForwordArrow();
		Thread.sleep(2000);
	}

	@Test(description="The Anti-Collission Warning System Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears",priority=6)
	@Feature("Anti-Collission Warning System Video Play Button")
	@Description("The Anti-Collission Warning System Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears")
	public void AntiCollissionWarningSystemPlayButton() throws InterruptedException
	{
		smarttechPage.antiCollissionWarningSystemPlayButton();
		Thread.sleep(2000);
	}


	@Test(description="The Hill Hold Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears",priority=7)
	@Feature("Hill Hold Video Play Button")
	@Description("The Hill Hold Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears")
	public void HillHoldPlayButton() throws InterruptedException
	{
		smarttechPage.hillHoldPlayButton();
		Thread.sleep(2000);
		smarttechPage.inflightSafetyBackwordArrow();
		Thread.sleep(2000);
	}

	@Test(description="The Remote Safety Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears",priority=8)
	@Feature("Remote Safety Video Play Button")
	@Description("The Remote Safety Video Play Button is clickable, and after the video plays, the button disappears. Once the video stops, the button reappears")
	public void RemoteSaftyVideoPlayButton() throws InterruptedException
	{
		smarttechPage.remoteSaftyVideoPlayButton();
		Thread.sleep(2000);
	}

	@Test(description="The Vehicle Diagnostics Text Button is clickable, and after clicking, the relevant video plays.",priority=9)
	@Feature("Vehicle Diagnostics Text Button")
	@Description("The Vehicle Diagnostics Text Button is clickable, and after clicking, the relevant video plays.")
	public void  VehicleDiagnostics()  throws InterruptedException
	{
		smarttechPage. vehicleDiagnostics() ;
		Thread.sleep(2000);
	}

	@Test(description="The Ride Analytics Text Button is clickable, and after clicking, the relevant video plays.",priority=10)
	@Feature("Ride Analytics Text Button")
	@Description("The Ride Analytics Text Button is clickable, and after clicking, the relevant video plays.")
	public void RideAnalytics() throws InterruptedException
	{
		smarttechPage.rideAnalytics();
		Thread.sleep(2000);
	}

	@Test(description="The Charge Limit Text Button is clickable, and after clicking, the relevant video plays.",priority=11)
	@Feature("Charge Limit Text Button")
	@Description("The Charge Limit Text Button is clickable, and after clicking, the relevant video plays.")
	public void ChargeLimit()throws InterruptedException
	{
		smarttechPage.chargeLimit();
		Thread.sleep(2000);
	}

	@Test(description="The Find My F77 Text Button is clickable, and after clicking, the relevant video plays.",priority=12)
	@Feature("Find My F77 Text Button")
	@Description("The Find My F77 Text Button is clickable, and after clicking, the relevant video plays.")
	public void FindMyF77() throws InterruptedException
	{
		smarttechPage.findMyF77();
		Thread.sleep(2000);
	}

	@Test(description="The Controls In Your Palm Text Button is clickable, and after clicking, the relevant video plays.",priority=13)
	@Feature("Controls In Your Palm Text Button")
	@Description("The Controls In Your Palm Text Button is clickable, and after clicking, the relevant video plays.")
	public void ControlsInYourPalm()throws InterruptedException
	{
		smarttechPage.controlsInYourPalm();
		Thread.sleep(2000);
	}

	@Test(description="The Being Connected Always Video Mute Button is clickable,allowing users to mute and unmute audio.",priority=14)
	@Feature("Being Connected Always Video Mute Button")
	@Description("The Being Connected Always Video Mute Button is clickable,allowing users to mute and unmute audio.")
	public void BeingConnectedAlwaysVideoMuteButton() throws InterruptedException
	{
		smarttechPage.beingConnectedAlwaysVideoMuteButton();
		Thread.sleep(2000);
	}

	@Test(description="The Radar Console Combat Button is clickable, and after clicking, the radar console switches to combat mode",priority=15)
	@Feature("Radar Console Combat Button")
	@Description("The Radar Console Combat Button is clickable, and after clicking, the radar console switches to combat mode")
	public void RadarConsoleCombat() throws InterruptedException
	{
		smarttechPage.radarConsoleCombat();
		Thread.sleep(2000);
	}

	@Test(description="The Radar Console Ballistic Button is clickable, and after clicking, the radar console switches to Ballistic mode",priority=16)
	@Feature("Radar Console Ballistic Button")
	@Description("The Radar Console Ballistic Button is clickable, and after clicking, the radar console switches to Ballistic mode")
	public void RadarConsoleBallistic() throws InterruptedException
	{
		smarttechPage.radarConsoleBallistic();
		Thread.sleep(2000);
	}

	@Test(description="The Radar Console Glide Button is clickable, and after clicking, the radar console switches to Glide mode",priority=17)
	@Feature("Radar Console Glide Button")
	@Description("The Radar Console Glide Button is clickable, and after clicking, the radar console switches to Glide mode")
	public void RadarConsoleGlide() throws InterruptedException
	{
		smarttechPage.radarConsoleGlide();
		Thread.sleep(2000);
	}

	@Test(description="The Radar Console Day Mode Button is clickable, and after clicking, the radar console switches to Day mode",priority=18)
	@Feature("Radar Console Day Mode Button")
	@Description("The Radar Console Day Mode Button is clickable, and after clicking, the radar console switches to Day mode")
	public void RadarConsoleDaymode() throws InterruptedException
	{
		smarttechPage.radarConsoleDaymode();
		Thread.sleep(2000);
	}

	@Test(description="The Radar Console Night Mode Button is clickable, and after clicking, the radar console switches to Night mode",priority=19)
	@Feature("Radar Console Night Mode Button")
	@Description("The Radar Console Night Mode Button is clickable, and after clicking, the radar console switches to Night mode")
	public void RadarConsoleNightmode() throws InterruptedException
	{
		smarttechPage.radarConsoleNightmode();
		Thread.sleep(2000);
	}

	@Test(description="The Radar Console 'Tap To See Details' Button is clickable, and after clicking, all gradient icons are displayed in the image",priority=20)
	@Feature("Radar Console Tap To See Details Button")
	@Description("The Radar Console 'Tap To See Details' Button is clickable, and after clicking, all gradient icons are displayed in the image")
	public void RadarConsoleTapToSeeDetails() throws InterruptedException
	{
		smarttechPage.radarConsoleTapToSeeDetails();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console WH/KM Gradient icon, the 'WH/KM' text is displayed.",priority=21)
	@Feature("Radar Console WH/KM Gradient Icon")
	@Description("After hovering the mouse over the Radar Console WH/KM Gradient icon, the 'WH/KM' text is displayed.")
	public void RadarConsoleWHKM() throws InterruptedException
	{
		smarttechPage.radarConsoleWHKM();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Odometer Gradient icon, the 'Odometer' text is displayed.",priority=22)
	@Feature("Radar Console Odometer Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Odometer Gradient icon, the 'Odometer' text is displayed.")
	public void RadarConsoleOdometer() throws InterruptedException
	{
		smarttechPage.radarConsoleOdometer();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Speed Gradient icon, the 'Speed' text is displayed.",priority=23)
	@Feature("Radar Console Speed Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Speed Gradient icon, the 'Speed' text is displayed.")
	public void RadarConsoleSpeed() throws InterruptedException
	{
		smarttechPage.radarConsoleSpeed();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Connectivity Gradient icon, the 'Connectivity' text is displayed.",priority=24)
	@Feature("Radar Console Connectivity Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Connectivity Gradient icon, the 'Connectivity' text is displayed.")
	public void RadarConsoleConnectivity() throws InterruptedException
	{
		smarttechPage.radarConsoleConnectivity();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console  Trip Gradient icon, the 'Trip' text is displayed.",priority=25)
	@Feature("Radar Console Trip Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Trip Gradient icon, the 'Trip' text is displayed.")
	public void  RadarConsoleTrip() throws InterruptedException
	{
		smarttechPage.radarConsoleTrip();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Soc Gradient icon, the 'Soc' text is displayed.",priority=26)
	@Feature("Radar Console Soc Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Soc Gradient icon, the 'Soc' text is displayed.")
	public void RadarConsoleSoc() throws InterruptedException
	{
		smarttechPage.radarConsoleSoc();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Range Gradient icon, the 'Range' text is displayed.",priority=27)
	@Feature("Radar Console Range Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Range Gradient icon, the 'Range' text is displayed.")
	public void RadarConsoleRange() throws InterruptedException
	{
		smarttechPage.radarConsoleRange();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Efficiency Bar Gradient icon, the 'Efficiency' text is displayed.",priority=28)
	@Feature("Radar Console Efficiency Bar Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Efficiency Bar Gradient icon, the 'Efficiency' text is displayed.")
	public void RadarConsoleEfficiencyBar()throws InterruptedException
	{
		smarttechPage.radarConsoleEfficiencyBar();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Motor Armed And Traction Level Gradient icon, the 'Motor Armed And Traction' text is displayed.",priority=29)
	@Feature("Radar Console Motor Armed And Traction Level")
	@Description("After hovering the mouse over the Radar Console Motor Armed And Traction Level Gradient icon, the 'Motor Armed And Traction' text is displayed.")
	public void RadarConsoleMotorArmedAndTractionLevel()throws InterruptedException
	{
		smarttechPage.radarConsoleMotorArmedAndTractionLevel();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Riding Mode Gradient icon, the 'Riding Mode' text is displayed.",priority=30)
	@Feature("Radar Console Riding Mode Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Riding Mode Gradient icon, the 'Riding Mode' text is displayed.")
	public void RadarConsoleRidingMode() throws InterruptedException
	{
		smarttechPage.radarConsoleRidingMode();
		Thread.sleep(2000);
	}

	@Test(description="After hovering the mouse over the Radar Console Regen Level Gradient icon, the 'Regen Level' text is displayed.",priority=31)
	@Feature("Radar Console Regen Level Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Regen Level Gradient icon, the 'Regen Level' text is displayed.")
	public void RadarConsoleRegenLevel() throws InterruptedException
	{
		smarttechPage.radarConsoleRegenLevel();
		Thread.sleep(2000);
	}


	@Test(description="After hovering the mouse over the Radar Console Hill Hold And Abs Gradient icon, the 'Hill Hold And Abs' text is displayed.",priority=32)
	@Feature("Radar Console Hill Hold And Abs Gradient Icon")
	@Description("After hovering the mouse over the Radar Console Hill Hold And Abs Gradient icon, the 'Hill Hold And Abs' text is displayed.")
	public void RadarConsoleHillHoldAndAbs() throws InterruptedException
	{
		smarttechPage.radarConsoleHillHoldAndAbs();
		Thread.sleep(2000);
	}

	@Test(description="The Radar Console 'Tap To See Details' Button is clickable, and after clicking, all gradient icons are disappears in the image",priority=33)
	@Feature("Radar Console Close Button")
	@Description("The Radar Console 'Tap To See Details' Button is clickable, and after clicking, all gradient icons are disappears in the image")
	public void RadarConsoleClose() throws InterruptedException
	{
		smarttechPage.radarConsoleClose();
		Thread.sleep(2000);
	}

	@Test(description="The Book Your F77 Button is clickable and successfully navigates to the corresponding Configure page.",priority=34)
	@Feature("Book Your F77 Button")
	@Description("The Book Your F77 Button is clickable and successfully navigates to the corresponding Configure page.")
	public void BookYourF77() throws InterruptedException
	{
		smarttechPage.bookYourF77();
		Thread.sleep(2000);
		navigateback();
		Thread.sleep(2000);	
	}

}
