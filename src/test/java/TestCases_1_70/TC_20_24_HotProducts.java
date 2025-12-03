package TestCases_1_70;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Elements.HomePage;
import Utility.BaseClass1;

public class TC_20_24_HotProducts extends BaseClass1
{
	@Test(priority = 1)
    public void hotProducts() throws InterruptedException {
		
		test=extent.createTest("TC_20_24_HotProducts");
		
		HomePage homepageobjects=PageFactory.initElements(driver, HomePage.class);
		
		
		WebElement name= homepageobjects.hotProducts;
		
		System.out.println(name.getText());
		test.log(Status.INFO, name.getText());
		
		WebElement pName=homepageobjects.hot_pname;
		
		
		System.out.println(pName.getText());
		
		test.log(Status.INFO,pName.getText() );
		
		WebElement price= homepageobjects.price_hot;
		
		System.out.println(price.getText());
		test.log(Status.INFO,price.getText() );
		
    }
    
    @Test(priority = 2)
    public void image() throws Throwable {
    	test=extent.createTest("Hot Products");
		
		HomePage homepageobjects=PageFactory.initElements(driver, HomePage.class);
		
		homepageobjects.hot_productImage.click();
		
		WebElement nameofproduct=homepageobjects.hot_productname;
		System.out.println(nameofproduct.getText());
		test.log(Status.INFO, nameofproduct.getText());
		
		
		
		driver.navigate().back();
		
		
		homepageobjects.hotproduct_rightArrow.click();
				
		
		homepageobjects.hotproduct_rightArrow.click();
		
             
         }

}
