package testCases;

import java.awt.AWTException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import PageObjects.ContactPage;
import baseClasses.baseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
//import io.qameta.allure.Story;
@Epic("India")


public class ContactTestlearn extends baseClass {
    
    ContactPage contactPage; // Declare contactPage at the class level to reuse in each test method
    
    @BeforeClass
    public void setup() throws InterruptedException {
        driver.get("https://www.ultraviolette.com/contact");
        contactPage = new ContactPage(driver);  
      
    }

    @Test(description="The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.",priority = 0)
    @Feature("General Query email link")
    @Description("The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.")
    public void GeneralQuery() throws InterruptedException, AWTException {
        contactPage.generalQuery();  
        Thread.sleep(2000); 
        robot();
    }

    @Test(description="The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.",priority = 1)
    @Feature("Grievances email link")
    @Description("The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.")
    public void Grievances() throws InterruptedException, AWTException {
        contactPage.grievances();  
        Thread.sleep(2000); 
        robot();
    }
    
    @Test(description="The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.",priority = 2)
    @Feature("Careers email link")
    @Description("The 'General Query' email link is clickable and successfully navigates to the corresponding General Query email page.")
    public void Careers() throws InterruptedException, AWTException {
        contactPage.careers();  
        Thread.sleep(2000); 
        robot();
    }
    
    @Test(description="The UV Headquarters address perfectly matches the actual address.",priority = 3)
    @Feature("Grievances email link")
    @Description("The UV Headquarters address perfectly matches the actual address.")
    public void uvHeadquarters()throws InterruptedException{
        contactPage.uvHeadquarters();  
        Thread.sleep(2000); 
    }
    
    @Test(description="The UV Hanger Direction image is clickable and successfully navigates to the corresponding UV Hanger map.",priority = 4)
    @Feature("Grievances email link")
    @Description("The UV Hanger Direction image is clickable and successfully navigates to the corresponding UV Hanger map.")
    public void UvHangerDirection() throws InterruptedException{
       parentToSwitch(contactPage.uv_hanger);
        Thread.sleep(2000); 
    } 
}
