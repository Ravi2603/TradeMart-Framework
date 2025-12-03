package TestCases_1_70;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Elements.HomePage;
import Utility.BaseClass1;

public class TC_18_19_FeatureProducts extends BaseClass1
{
	@Test(priority = 1)
    public void featureProducts() throws InterruptedException {
		
		test=extent.createTest("TC_18_19_FeatureProducts");
		
		HomePage homepageobjects=PageFactory.initElements(driver, HomePage.class);
    	//Details of the Product
		homepageobjects.productImage.click();
		
		// Read product header
        WebElement details = homepageobjects.productdetails;
        String productName = details.getText();
        test.log(Status.INFO,"Product Name: " + productName);
        System.out.println("Product Name: " + productName);
		Thread.sleep(2000);
		
		driver.navigate().back();
		
		Thread.sleep(2000);
		
		//Clicking on the Right Arrow
		homepageobjects.product_rightArrow.click();
		
		Thread.sleep(2000);
		
		//Clicking on the Left Arrow
		homepageobjects.product_rightArrow.click();
    }
    

}
