package TestCases_1_70;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import Elements.HomePage;
import Utility.BaseClass1;

public class TC_1_17_HomePage extends BaseClass1 {

    @Test(priority = 1)
    public void menus() {
        test = extent.createTest("TC_1_17_HomePage");
        HomePage homepageobject=PageFactory.initElements(driver, HomePage.class);

        List<WebElement> menus = homepageobject.allmenus;
        
        System.out.println("Menus:");
        for (WebElement menu : menus) {
            System.out.println(menu.getText());
            test.log(Status.INFO, menu.getText());
        }
    }

    @Test(priority = 2)
    public void featuredProducts() {
        test = extent.createTest("Featured Products Info");
        HomePage homepageobject=  PageFactory.initElements(driver, HomePage.class);

        WebElement products = homepageobject.featureProducts;
        System.out.println("Product Name: "+products.getText());
        test.log(Status.INFO, products.getText());
	     
	     WebElement price=homepageobject.priceoffeature;
	     
	     System.out.println("Product Price: "+ price.getText());
        
	     test.log(Status.INFO, price.getText());
        
        }
    }

