package PageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import baseClasses.basePage;

public class HomePage extends basePage {

	//Constructor

	public HomePage(WebDriver driver)
	{
		super(driver);
	}

	//Locators 

	public @FindBy(xpath="//*[@id=\"home-configure-expanded-btn\"]")
	WebElement F77_Button;

	public 	@FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[5]/div/div[1]/video")
	WebElement Tech_park_video;

	public @FindBy(xpath="//*[@id=\"home-jet-mute-video-btn\"]/img")
	WebElement Tech_park_video_Mute_Button;

	public @FindBy(xpath="//*[@id=\"home-jet-replay-video-btn\"]/img")
	WebElement Tech_park_video_Replay_Button;

	public 	@FindBy(id="portfolio-card-title-1")
	WebElement Street_Button;

	public 	@FindBy(id="portfolio-card-title-2")
	WebElement Sport_Button;

	public 	@FindBy(id="configure-button")
	WebElement Configure_Your_F77_Button;

	public @FindBy(id="home-performance-category-selected-power-label")
	WebElement Power_Text_Button;

	public @FindBy(id="home-performance-category-selected-torque-label")
	WebElement Torque_Text_Button;

	public @FindBy(id="home-performance-category-selected-range-label")
	WebElement Range_Text_Button;

	public @FindBy(id="home-performance-category-selected-top speed-label")
	WebElement Top_Speed_Text_Button;

	public @FindBy(xpath="//p[text()='Download Full Specifications']")
	WebElement Download_Spec_Sheet;

	public @FindBy(xpath="//*[@id=\"spec-popup\"]/div[2]/div[1]/img")
	WebElement F77_Superstreet_Popup_Arrow;

	public @FindBy(xpath="//*[@id=\"spec-popup\"]/div[2]/div[2]/img")
	WebElement F77_Mach2_Popup_Arrow;

	public @FindBy(xpath="//*[@id=\"spec-popup\"]/div[1]/img[2]")
	WebElement Spec_Sheet_Popup_Close_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[9]/div/div[1]/div/div/img")
	WebElement Book_Test_Ride_Button;

	public @FindBy(id="home-medias-indicator-4")
	WebElement Media_Reviews_Content_Button5;

	public @FindBy(id="home-medias-indicator-3")
	WebElement Media_Reviews_Content_Button4;

	public @FindBy(id="home-medias-indicator-2")
	WebElement Media_Reviews_Content_Button3;

	public @FindBy(id="home-medias-indicator-1")
	WebElement Media_Reviews_Content_Button2;

	public @FindBy(id="home-medias-indicator-0")
	WebElement Media_Reviews_Content_Button1;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[10]/div/div[2]/div[2]/div[2]/p")
	WebElement View_F77_Videos_Text_Button; 

	public @FindBy(id="home-performance-learn-more-btn")
	WebElement Learn_More_Button;

	public @FindBy(xpath="(//*[@id=\"spoticon-new-console-themes-img\"])[1]")
	WebElement New_Console_Themes;

	public @FindBy(xpath="(//*[@id=\"spoticon-delta-watch-img\"])[1]")
	WebElement Delta_Watch;

	public @FindBy(id="spoticon-anti-collision-warning-system-img")
	WebElement Anti_Collision_Warning_System;

	public @FindBy(id="spoticon-remote-lockdown-img")
	WebElement Remote_Lockdown;

	public @FindBy(id="spoticon-crash-alert-img")
	WebElement Crash_Alert;

	public @FindBy(id="spoticon-low-tyre-pressure-alerts-img")
	WebElement Low_Tyre_Pressure_Alerts;

	public @FindBy(xpath="(//*[@id=\"home-jet-start-video-btn\"]/img)[3]")
	WebElement Sound_Of_The_Future;

	public @FindBy(xpath="//*[@id=\"home-jet-mute-video-btn\"]/img")
	WebElement Sound_Of_The_Future_Mute_Button;

	public @FindBy(xpath="//*[@id=\"home-jet-replay-video-btn\"]/img")
	WebElement Sound_Of_The_Future_Replay_Button;

	public @FindBy(id="home-personality-airstrike-img")
	WebElement Sharp_And_Charismatic;

	public @FindBy(id="home-personality-laser-img")
	WebElement Passion_And_Adrenaline;

	public @FindBy(id="home-personality-shadow-img")
	WebElement Covert_And_Enigmatic;

	public @FindBy(id="home-personality-airstrike-mute-video-btn")
	WebElement Sharp_And_Charismatic_Mute_Button;

	public @FindBy(id="home-personality-laser-mute-video-btn")
	WebElement Passion_And_Adrenaline_Mute_Button;

	public @FindBy(id="home-personality-shadow-mute-video-btn")
	WebElement  Covert_And_Enigmatic_Mute_Button;

	public @FindBy(id="home-slider-advanced-5-levels-of-safety-1-mechanical-play-btn")
	WebElement  Advanced_5Levels_Of_Safety_1st_Video;

	public @FindBy(id="home-slider-advanced-5-levels-of-safety-2-technical-play-btn")
	WebElement   Advanced_5Levels_Of_Safety_2nd_Video;

	public @FindBy(id="home-slider-advanced-5-levels-of-safety-3-mechanical-play-btn")
	WebElement  Advanced_5Levels_Of_Safety_3rd_Video;

	public @FindBy(id="home-slider-advanced-5-levels-of-safety-4-technical-play-btn")
	WebElement  Advanced_5Levels_Of_Safety_4rd_Video;

	public @FindBy(xpath="(//*[@id=\"heading\"]/div[3]/button[2]/img)[1]")
	WebElement Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button;

	public @FindBy(xpath="(//*[@id=\"heading\"]/div[3]/button[1]/img)[1]")
	WebElement Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button;

	public @FindBy(id="home-slider-take-charge-2-technical-play-btn")
	WebElement Take_Charge_Video_Play_Button;

	public @FindBy(xpath="(//*[@id=\"heading\"]/div[3]/button[2]/img)[2]")
	WebElement Take_Charge_Forword_Arrow_Button;

	public @FindBy(xpath="(//*[@id=\"heading\"]/div[3]/button[1]/img)[2]")
	
	WebElement Take_Charge_Backword_Arrow_Button;

	public @FindBy(id="home-performance-category-selected-traction control-label")
	WebElement Traction_Control;

	public @FindBy(id="home-performance-category-selected-dynamic regen-label")
	WebElement Dynamic_Regen;

	public @FindBy(id="home-performance-category-selected-delta watch-label")
	WebElement Delta_Watch_Feature;

	public @FindBy(id="home-performance-category-selected-hill hold-label")
	WebElement Hill_Hold;

	public @FindBy(id="home-performance-category-selected-park assist-label")
	WebElement Park_Assist;

	public @FindBy(id="home-performance-learn-more-btn")
	WebElement Learn_More;

	public @FindBy(xpath="(//*[@id=\"heading\"]/div[3]/button[2]/img)[3]")
	WebElement F77_Videos_Forword_Button;

	public @FindBy(xpath="(//*[@id=\"heading\"]/div[3]/button[1]/img)[3]")
	WebElement F77_Videos_Backword_Button;

	//Action methods

	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette : High-Performance Electric Vehicles"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void f77Button() 
	{
		F77_Button.click();
	}

	public void techParkVideo() throws InterruptedException
	{
		//((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", Tech_park_video);
		//Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveToElement(Tech_park_video).click().perform();
		Thread.sleep(3000);
	}

	public void techParkvideoMuteButton() {

		Tech_park_video_Mute_Button.click();	
	}

	public void techparkvideoReplayButton() {

		Tech_park_video_Replay_Button.click();	
	}

	public void streetButton() {

		Street_Button.click();	
	}

	public void sportButton()
	{
		Sport_Button.click();
	}

	public void  configureYourF77Button()
	{
		Configure_Your_F77_Button.click();
	}

	public void powerTextButton()
	{
		Power_Text_Button.click();	
	}

	public void torqueTextButton()
	{
		Torque_Text_Button.click();	
	}

	public void rangeTextButton()
	{
		Range_Text_Button.click();	
	}

	public void topSpeedTextButton()
	{
		Top_Speed_Text_Button.click();	
	}

	public void  downloadSpecSheet()
	{
		Download_Spec_Sheet.click();	
	}

	public void f77SuperstreetPopupArrow()
	{
		F77_Superstreet_Popup_Arrow.click();	
	}

	public void f77Mach2PopupArrow()
	{
		F77_Mach2_Popup_Arrow.click();	
	}

	public void specSheetPopupCloseButton()
	{
		Spec_Sheet_Popup_Close_Button.click();	
	}

	public void bookTestRideButton()
	{
		Book_Test_Ride_Button.click();	
	}

	public void mediaReviewsContentButton5()
	{
		Media_Reviews_Content_Button5.click();	
	}

	public void mediaReviewsContentButton4()
	{
		Media_Reviews_Content_Button4.click();	
	}

	public void mediaReviewsContentButton3()
	{
		Media_Reviews_Content_Button3.click();	
	}

	public void mediaReviewsContentButton2()
	{
		Media_Reviews_Content_Button2.click();	
	}

	public void mediaReviewsContentButton1()
	{
		Media_Reviews_Content_Button1.click();	
	}

	public void viewF77VideosTextButton() throws InterruptedException

	{	
		Actions act = new Actions(driver);
		act.moveToElement(View_F77_Videos_Text_Button).click().perform();
		Thread.sleep(3000);

	}

	public void learnMoreButton()
	{
		Learn_More_Button.click();	
	}

	public void newConsoleThemes()
	{
		New_Console_Themes.click();	
	}

	public void deltaWatch()
	{
		Delta_Watch.click();	
	}

	public void antiCollisionWarningSystem()
	{
		Anti_Collision_Warning_System.click();	
	}

	public void remoteLockdown()
	{
		Remote_Lockdown.click();	
	}

	public void crashAlert()
	{
		Crash_Alert.click();	
	}

	public void lowTyrePressureAlerts()
	{
		Low_Tyre_Pressure_Alerts.click();	
	}

	public void soundOfTheFuture() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Sound_Of_The_Future).click().build().perform();
		Thread.sleep(3000);

	}

	public void soundOfTheFutureMuteButton()
	{
		Sound_Of_The_Future_Mute_Button.click();	
	}

	public void soundOfTheFutureReplayButton()
	{
		Sound_Of_The_Future_Replay_Button.click();	
	}

	public void sharpAndCharismatic()
	{
		Sharp_And_Charismatic.click();	
	}

	public void passionAndAdrenaline()
	{
		Passion_And_Adrenaline.click();	
	}

	public void covertAndEnigmatic()
	{
		Covert_And_Enigmatic.click();	
	}

	public void  sharpAndCharismaticMuteButton()  
	{
		Sharp_And_Charismatic_Mute_Button.click();	
	}

	public void  passionAndAdrenalineMuteButton()
	{
		Passion_And_Adrenaline_Mute_Button.click();	
	}

	public void covertAndEnigmaticMuteButton()
	{
		Covert_And_Enigmatic_Mute_Button.click();	
	}

	public void advanced5LevelsOfSafety1stVideo()
	{
		Advanced_5Levels_Of_Safety_1st_Video.click();	
	}

	public void advanced5LevelsOfSafety2ndVideo()
	{
		Advanced_5Levels_Of_Safety_2nd_Video.click();	
	}

	public void advanced5LevelsOfSafety3rdVideo()
	{
		Advanced_5Levels_Of_Safety_3rd_Video.click();	
	}

	public void advanced5LevelsOfSafety4rdVideo()
	{
		Advanced_5Levels_Of_Safety_4rd_Video.click();	
	}

	public void advanced5LevelsOfSafetyVideosForwordArrowButton()
	{
		Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button.click();	
	}

	public void advanced5LevelsOfSafetyVideosBackwordArrowButton()
	{
		Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button.click();	
	}

	public void takeChargeVideoPlayButton()
	{
		Take_Charge_Video_Play_Button.click();	
	}

	public void takeChargeForwordArrowButton()
	{
		Take_Charge_Forword_Arrow_Button.click();	
	}

	public void takeChargeBackwordArrowButton()
	{
		Take_Charge_Backword_Arrow_Button.click();
	}

	public void tractionControl()
	{
		Traction_Control.click();
	}

	public void dynamicRegen()
	{
		Dynamic_Regen.click();
	}

	public void deltaWatchFeature()
	{
		Delta_Watch_Feature.click();
	}

	public void hillHold()
	{
		Hill_Hold.click();
	}

	public void parkAssist()
	{
		Park_Assist.click();
	}

	public void learnMore()
	{
		Learn_More.click();
	}

	public void f77VideosForwordButton() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(F77_Videos_Forword_Button).click().build().perform();
		Thread.sleep(3000);
	}


	public void  f77VideosBackwordButton() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(F77_Videos_Backword_Button).click().perform();
		Thread.sleep(3000);

	}
}

