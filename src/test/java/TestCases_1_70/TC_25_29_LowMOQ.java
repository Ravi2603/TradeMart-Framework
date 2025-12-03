package TestCases_1_70;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Elements.HomePage;
import Utility.BaseClass1;

public class TC_25_29_LowMOQ extends BaseClass1
{
	@Test(priority = 1)
    public void hotProducts() throws InterruptedException {
		
		test=extent.createTest("TC_25_29_LowMOQ");
		
		HomePage homepageobjects=PageFactory.initElements(driver, HomePage.class);
		
		
		WebElement name= homepageobjects.Low_MOQ;
		
		System.out.println(name.getText());
		test.log(Status.INFO, name.getText());
		
		WebElement pName=homepageobjects.Low_Pname;
		
		
		System.out.println(pName.getText());
		
		test.log(Status.INFO,pName.getText() );
		
		WebElement price= homepageobjects.low_MOQ_price;
		
		System.out.println(price.getText());
		test.log(Status.INFO,price.getText() );
		
    }
    
    @Test(priority = 2)
    public void image() throws Throwable {
    	test=extent.createTest("Low_MOQ Products");
		
		HomePage homepageobjects=PageFactory.initElements(driver, HomePage.class);
		
		homepageobjects.low_moq_Image.click();
		
		WebElement nameofproduct=homepageobjects.low_productname;
		System.out.println(nameofproduct.getText());
		test.log(Status.INFO, nameofproduct.getText());
		
		
		
		driver.navigate().back();
		
		
		homepageobjects.low_moq_upArrow.click();
				
		
		homepageobjects.low_moq_downArrow.click();
    }

}
