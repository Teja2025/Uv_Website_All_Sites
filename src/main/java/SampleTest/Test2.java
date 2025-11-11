package SampleTest;


	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.testng.annotations.Test;

	public class Test2 extends baseTest {

	    @Test
	    public void clickPlayVideo() throws InterruptedException {
	        WebElement playVideo = driver.findElement(By.xpath("(//div[text()='PLAY VIDEO'])[1]"));
	        playVideo.click();
	        System.out.println("Clicked on 'PLAY VIDEO'");
	        Thread.sleep(2000); // Optional wait for video loading
	    }
	}



