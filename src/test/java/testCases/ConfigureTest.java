package testCases;

import org.testng.annotations.Test;

import baseClasses.baseClass;

public class ConfigureTest extends baseClass {
	
	@Test(groups={"Sanity","Master"})
	
	public void Configure() throws InterruptedException
	{
		driver.get("https://www.ultraviolette.com/configure");
		Thread.sleep(2000);
		
	}

}
