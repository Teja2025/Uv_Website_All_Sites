package SampleTest;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.testng.annotations.Test;

	public class Test1 extends baseTest {

	    @Test
	    public void clickUVRacing() throws InterruptedException {
	        WebElement racingElement = driver.findElement(By.xpath("//p[text()='UV Racing']"));
	        racingElement.click();
	        System.out.println("Clicked on 'UV Racing'");
	        Thread.sleep(2000); // Optional wait for animation/transition
	    }
	}


