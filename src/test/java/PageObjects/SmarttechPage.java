package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class SmarttechPage extends basePage {


	//Constructor
	public SmarttechPage(WebDriver driver){
		super(driver);
	}

	//Locator 

	public 	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[2]/div[2]/div[1]/div[2]/button/img")
	WebElement  Introducing_Ultraviolette_Video_Mute_Button;

	public	@FindBy(xpath="//*[@id=\"alert-desktop-0\"]/h1")
	WebElement  Movement_And_Fallalert;

	public	@FindBy(xpath="//*[@id=\"alert-desktop-1\"]/h1")
	WebElement Towing_Alert;

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[6]/div[2]/div[2]/div/div/div/img")
	WebElement Uvdsc_Video_Play_Button;

	public	@FindBy(id="home-slider-traction-control-4-levels-of-traction-control-ensure-the-tyres-always-"
			+ "stick-well-to-any-terrain-when-you-go-ballistic.-index--index-play-btn")
	WebElement Traction_Control_Play_Button;

	public	@FindBy(id="home-slider-anti-collission-warning-system-while-decelerating-with-regen,-a.c.w.s.-ensures-that-the-tail-light-blinks-akin-to-aircraft-"
			+ "beacon-lights-to-alert-other-vehicles-behind-you.-index--index-play-btn")
	WebElement Anti_Collission_Warning_System_Play_Button;

	public	@FindBy(id="home-slider-hillhold-no-matter-the-incline,-the-f77-mach-2-remains-steady-and-in-place-without-engaging-the-brakes.-index--index-play-btn")
	WebElement Hill_Hold_Play_Button;

	public	@FindBy(xpath="//*[@id=\"heading\"]/div/button[2]/img")
	WebElement Inflight_Safety_Forword_Arrow;

	public	@FindBy(xpath="//*[@id=\"heading\"]/div/button[1]/img")
	WebElement Inflight_Safety_Backword_Arrow;

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[8]/img")
	WebElement Remote_Safty_Video_Play_Button;

	public	@FindBy(xpath="//*[@id=\"alert-item-desktop-0\"]/h1")
	WebElement Vehicle_Diagnostics;

	public	@FindBy(xpath="//*[@id=\"alert-item-desktop-1\"]/h1")
	WebElement Ride_Analytics;

	public	@FindBy(xpath="//*[@id=\"alert-item-desktop-2\"]/h1")
	WebElement Charge_Limit;

	public	@FindBy(xpath="//*[@id=\"alert-item-desktop-3\"]/h1")
	WebElement FindMyF77;

	public	@FindBy(xpath="//*[@id=\"alert-item-desktop-4\"]/h1")
	WebElement Controls_In_Your_Palm;

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[11]/div[1]/div/button/img")
	WebElement Being_Connected_Always_Video_Mute_Button;

	public	@FindBy(id="smarttech-radar-console-C-mode-btn-label")
	WebElement Radar_Console_Combat;

	public	@FindBy(id="smarttech-radar-console-B-mode-btn-label")
	WebElement Radar_Console_Ballistic;

	public	@FindBy(id="smarttech-radar-console-G-mode-btn-label")
	WebElement Radar_Console_Glide;

	public	@FindBy(xpath="//*[@id=\"smarttech-radar-console-toggle-theme-btn\"]/div[2]")
	WebElement Radar_Console_Daymode;

	public	@FindBy(xpath="//*[@id=\"smarttech-radar-console-toggle-theme-btn\"]/div[3]")
	WebElement Radar_Console_Nightmode;

	public	@FindBy(xpath="(//h1[text()='TAP TO SEE DETAILS'])[1]")
	WebElement Radar_Console_Tap_To_See_Details;

	public	@FindBy(id="smarttech-radar-console-icon-1")
	WebElement Radar_Console_WHKM;

	public @FindBy(id="smarttech-radar-console-icon-2")
	WebElement Radar_Console_Odometer;

	public	@FindBy(id="smarttech-radar-console-icon-3")
	WebElement Radar_Console_Speed;

	public	@FindBy(id="smarttech-radar-console-icon-4")
	WebElement Radar_Console_Connectivity;

	public	@FindBy(id="smarttech-radar-console-icon-5")
	WebElement Radar_Console_Trip;

	public	@FindBy(id="smarttech-radar-console-icon-6")
	WebElement Radar_Console_Soc;

	public	@FindBy(id="smarttech-radar-console-icon-7")
	WebElement  Radar_Console_Range;

	public	@FindBy(id="smarttech-radar-console-icon-8")
	WebElement Radar_Console_Efficiency_Bar;

	public	@FindBy(id="smarttech-radar-console-icon-9")
	WebElement Radar_Console_Motor_Armed_And_Traction_Level;

	public	@FindBy(id="smarttech-radar-console-icon-10")
	WebElement Radar_Console_Riding_Mode;

	public	@FindBy(id="smarttech-radar-console-icon-11")
	WebElement Radar_Console_Regen_Level;

	public	@FindBy(id="smarttech-radar-console-icon-12")
	WebElement Radar_Console_Hill_Hold_And_Abs;

	public	@FindBy(xpath="(//h1[text()='Close'])[1]")
	WebElement Radar_Console_Close;

	public	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[14]/div[4]/a/img")
	WebElement Book_Your_F77;

	//Action Methods
	
	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("ultraviolette.com/smarttech"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void introducingUltravioletteVideoMuteButton() {
		Introducing_Ultraviolette_Video_Mute_Button.click();
	}

	public void movementAndFallalert() {
		Movement_And_Fallalert.click();

	}

	public void towingAlert() {
		Towing_Alert.click();
	}

	public void uvdscVideoPlayButton() {
		Uvdsc_Video_Play_Button.click();
	}

	public void tractionControlPlayButton() {
		Traction_Control_Play_Button.click();
	}

	public void antiCollissionWarningSystemPlayButton() {
		Anti_Collission_Warning_System_Play_Button.click();
	}

	public void hillHoldPlayButton(){
		Hill_Hold_Play_Button.click();
	}
	
	public void inflightSafetyForwordArrow(){
		Inflight_Safety_Forword_Arrow.click();
	}
	
	public void inflightSafetyBackwordArrow(){
		Inflight_Safety_Backword_Arrow.click();
	}

	public void remoteSaftyVideoPlayButton() {
		Remote_Safty_Video_Play_Button.click();
	}

	public void vehicleDiagnostics() {
		Vehicle_Diagnostics.click();
	}

	public void rideAnalytics() {
		Ride_Analytics.click();
	}

	public void  chargeLimit() {
		Charge_Limit.click();
	}

	public void findMyF77() {
		FindMyF77.click();
	}

	public void controlsInYourPalm(){
		Controls_In_Your_Palm.click();
	}

	public void beingConnectedAlwaysVideoMuteButton() {
		Being_Connected_Always_Video_Mute_Button.click();
	}

	public void radarConsoleCombat() {
		Radar_Console_Combat.click();
	}

	public void  radarConsoleBallistic() {
		Radar_Console_Ballistic.click();
	}

	public void radarConsoleGlide() {
		Radar_Console_Glide.click();
	}

	public void radarConsoleDaymode() {
		Radar_Console_Daymode.click();
	}

	public void radarConsoleNightmode() {
		Radar_Console_Nightmode.click();
	}

	public void radarConsoleTapToSeeDetails() {
		Radar_Console_Tap_To_See_Details.click();
	}

	public void radarConsoleWHKM() {
		Radar_Console_WHKM.click();
	}

	public void radarConsoleOdometer() {
		Radar_Console_Odometer.click();
	}

	public void radarConsoleSpeed() {
		Radar_Console_Speed.click();
	}

	public void radarConsoleConnectivity() {
		Radar_Console_Connectivity.click();
	}

	public void  radarConsoleTrip() {
		Radar_Console_Trip.click();
	}

	public void radarConsoleSoc() {
		Radar_Console_Soc.click();
	}

	public void radarConsoleRange() {
		Radar_Console_Range.click();
	}

	public void radarConsoleEfficiencyBar() {
		Radar_Console_Efficiency_Bar.click();
	}

	public void radarConsoleMotorArmedAndTractionLevel() {
		Radar_Console_Motor_Armed_And_Traction_Level.click();
	}

	public void  radarConsoleRidingMode() {
		Radar_Console_Riding_Mode.click();
	}

	public void radarConsoleRegenLevel() {
		Radar_Console_Regen_Level.click();
	}

	public void radarConsoleHillHoldAndAbs() {
		Radar_Console_Hill_Hold_And_Abs.click();
	}

	public void radarConsoleClose() {
		Radar_Console_Close.click();
	}

	public void bookYourF77() {
		Book_Your_F77.click();
	}

}
