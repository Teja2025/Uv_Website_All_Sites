package testCases;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.PressPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class PressTest extends baseClass {
	PressPage pressPage;


	@BeforeClass
	public void setup() throws InterruptedException
	{
		driver.get("https://www.ultraviolette.com/press");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
		pressPage=new PressPage(driver); 
	}  


	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void PageTitle() {
		pressPage.pageTitle();

	}
	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Top_News1() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line1);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line1);
		pressPage.read_More_Selector_Line1();
		waitForElementToBeVisible(pressPage.Read_More_Button1);
		waitForElementToBeClickable(pressPage.Read_More_Button1);
		parentToSwitch(pressPage.Read_More_Button1);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Top_News2() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line2);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line2);
		pressPage.read_More_Selector_Line2();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line2);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line2);
		parentToSwitch(pressPage.Read_More_Button2);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Top_News3() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line3);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line3);
		pressPage.read_More_Selector_Line3();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line3);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line3);
		parentToSwitch(pressPage.Read_More_Button3);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Top_News4() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line4);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line4);
		pressPage.read_More_Selector_Line4();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line4);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line4);
		parentToSwitch(pressPage.Read_More_Button4);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Top_News5() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line5);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line5);
		pressPage.read_More_Selector_Line5();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line5);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line5);
		parentToSwitch(pressPage.Read_More_Button5);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Top_News6() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line6);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line6);
		pressPage.read_More_Selector_Line6();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line6);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line6);
		parentToSwitch(pressPage.Read_More_Button6);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void Top_News7() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line7);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line7);
		pressPage.read_More_Selector_Line7();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line7);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line7);
		parentToSwitch(pressPage.Read_More_Button7);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 8)
	@Feature("")
	@Description("")
	public void Top_News8() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line8);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line8);
		pressPage.read_More_Selector_Line8();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line8);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line8);
		parentToSwitch(pressPage.Read_More_Button8);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 9)
	@Feature("")
	@Description("")
	public void Top_News9() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line9);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line9);
		pressPage.read_More_Selector_Line9();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line9);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line9);
		parentToSwitch(pressPage.Read_More_Button9);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 10)
	@Feature("")
	@Description("")
	public void Top_News10() throws InterruptedException {
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line10);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line10);
		pressPage.read_More_Selector_Line10();
		waitForElementToBeVisible(pressPage.Read_More_Selector_Line10);
		waitForElementToBeClickable(pressPage.Read_More_Selector_Line10);
		parentToSwitch(pressPage.Read_More_Button10);
		Thread.sleep(4000);
	}


		@Test(description="",priority = 11)
		@Feature("")
		@Description("")
		public void Uv_Stories_1st_Image() throws InterruptedException {
			scrollToElement(pressPage.Uv_Stories_1st_Image);
			parentToSwitch(pressPage.Uv_Stories_1st_Image);
		}
	
		@Test(description="",priority = 12)
		@Feature("")
		@Description("")
		public void Uv_Stories_2nd_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_2nd_Image);
		}
	
		@Test(description="",priority = 13)
		@Feature("")
		@Description("")
		public void Uv_Stories_3rd_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_3rd_Image);
		}
	
		@Test(description="",priority = 14)
		@Feature("")
		@Description("")
		public void Uv_Stories_4th_Image() throws InterruptedException {
			scrollToElement(pressPage.Uv_Stories_4th_Image);
			parentToSwitch(pressPage.Uv_Stories_4th_Image);
		}
	
		@Test(description="",priority = 15)
		@Feature("")
		@Description("")
		public void Uv_Stories_5th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_5th_Image);
		}
	
		@Test(description="",priority = 16)
		@Feature("")
		@Description("")
		public void Uv_Stories_6th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_6th_Image);
		}
	
		@Test(description="",priority = 17)
		@Feature("")
		@Description("")
		public void  View_More_Button() throws InterruptedException {
			pressPage.view_More_Button();
			waitForElementToBeClickable(pressPage.View_More_Button);
			Thread.sleep(3000);
		}
	
		@Test(description="",priority = 18)
		@Feature("")
		@Description("")
		public void Uv_Stories_7th_Image() throws InterruptedException {
			scrollToElement(pressPage.Uv_Stories_7th_Image);
			parentToSwitch(pressPage.Uv_Stories_7th_Image);
		}
	
		@Test(description="",priority = 19)
		@Feature("")
		@Description("")
		public void Uv_Stories_8th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_8th_Image);
		}
	
		@Test(description="",priority = 20)
		@Feature("")
		@Description("")
		public void Uv_Stories_9th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_9th_Image);
		}
	
		@Test(description="",priority = 21)
		@Feature("")
		@Description("")
		public void Uv_Stories_10th_Image() throws InterruptedException {
			scrollToElement(pressPage.Uv_Stories_10th_Image);
			parentToSwitch(pressPage.Uv_Stories_10th_Image);
		}
	
		@Test(description="",priority = 22)
		@Feature("")
		@Description("")
		public void Uv_Stories_11th_Image() throws InterruptedException {
			pressPage.view_More_Button();
			parentToSwitch(pressPage.Uv_Stories_11th_Image);
		}
	
		@Test(description="",priority = 23)
		@Feature("")
		@Description("")
		public void Uv_Stories_12th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_12th_Image);
			pressPage.view_More_Button();
		}
	
		@Test(description="",priority = 24)
		@Feature("")
		@Description("")
		public void Uv_Stories_13th_Image() throws InterruptedException {
			scrollToElement(pressPage.Uv_Stories_13th_Image);
			parentToSwitch(pressPage.Uv_Stories_13th_Image);
		}
	
		@Test(description="",priority = 25)
		@Feature("")
		@Description("")
		public void Uv_Stories_14th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_14th_Image);
		}
	
		@Test(description="",priority = 26)
		@Feature("")
		@Description("")
		public void Uv_Stories_15th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_15th_Image);
		}
	
		@Test(description="",priority = 27)
		@Feature("")
		@Description("")
		public void Uv_Stories_16th_Image() throws InterruptedException {
			scrollToElement(pressPage.Uv_Stories_16th_Image);
			parentToSwitch(pressPage.Uv_Stories_16th_Image);
		}
	
		@Test(description="",priority = 28)
		@Feature("")
		@Description("")
		public void Uv_Stories_17th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_17th_Image);
		}
		
		@Test(description="",priority = 29)
		@Feature("")
		@Description("")
		public void Uv_Stories_18th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_18th_Image);
		}
		
		@Test(description="",priority = 30)
		@Feature("")
		@Description("")
		public void Uv_Stories_19th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_19th_Image);
		}
		
		@Test(description="",priority = 31)
		@Feature("")
		@Description("")
		public void Uv_Stories_20th_Image() throws InterruptedException {
			parentToSwitch(pressPage.Uv_Stories_20th_Image);
		}
	
		@Test(description="",priority = 32)
		@Feature("")
		@Description("")
		public void Read_More_Button() throws InterruptedException {
			scrollToElement(pressPage.Read_More_Button);
			parentToSwitch(pressPage.Read_More_Button);
			Thread.sleep(3000);
		}
		
		@Test(description="",priority = 33)
		@Feature("")
		@Description("")
		public void Award_Section() throws InterruptedException {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(450,500)");
			Thread.sleep(3000);
		}
	
		@Test(description="",priority = 34)
		@Feature("")
		@Description("")
		public void Choose_Your_Ride_Button() throws InterruptedException {
			scrollToElement(pressPage.Choose_Your_Ride_Button);
			pressPage.choose_Your_Ride_Button();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

}
