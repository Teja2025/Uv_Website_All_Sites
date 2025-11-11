package testCases;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.RetailPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class RetailTest extends baseClass{

	RetailPage retailPage;

	@BeforeClass
	public void setup() {
		driver.get("https://www.ultraviolette.com/retail");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		retailPage=new RetailPage(driver);
	}

		@Test(description="", priority=0)
		@Feature("")
		@Description("")
		public void Apply_Now() {
			retailPage.apply_Now();
			navigateback();
		}
	
		@Test(description="", priority=1)
		@Feature("")
		@Description("")
		public void Enter_The_Space() throws InterruptedException {
			waitForElementToBeVisible(retailPage.Enter_The_Space);
			waitForElementToBeClickable(retailPage.Enter_The_Space);
			retailPage.enter_The_Space();
			Thread.sleep(4000);
			retailPage.close_Button();
		}

//	@Test(description=".", priority=0)
//	@Feature("")
//	@Description(".")
//	public void TechDesign_Lifestyle_ArrowButtons() throws InterruptedException {
//
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollTo(0,4000)");
//		for (int i = 1; i <= 2; i++) {
//			waitForElementToBeVisible(retailPage.TechDesign_Lifestyle_Farword_Arrow);
//			waitForElementToBeClickable(retailPage.TechDesign_Lifestyle_Farword_Arrow);
//			retailPage.techDesign_Lifestyle_Farword_Arrow();
//			Thread.sleep(3000);
//		}
//		for (int i = 1; i <= 2; i++) {
//			waitForElementToBeVisible(retailPage.TechDesign_Lifestyle_Backword_Arrow);
//			waitForElementToBeClickable(retailPage.TechDesign_Lifestyle_Backword_Arrow);
//			retailPage.techDesign_Lifestyle_Backword_Arrow();
//			Thread.sleep(3000);
//		}
//	}	
		@Test(description="", priority=2)
		@Feature("")
		@Description("")
		public void Join_Ultraviolette() throws InterruptedException {
			waitForElementToBeVisible(retailPage.Join_Ultraviolette);
			waitForElementToBeClickable(retailPage.Join_Ultraviolette);
			retailPage.join_Ultraviolette();
			Thread.sleep(2000);
			navigateback();
		}

}