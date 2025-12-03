package TestCases_1_70;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Elements.HomePage;
import Utility.BaseClass1;

public class TC_30_39_Elec_Comp extends BaseClass1
{
	@Test(priority = 1)
    public void submenus() throws InterruptedException 
	{  test=extent.createTest("Electrical Components Menu");
		HomePage pgobject=PageFactory.initElements(driver, HomePage.class);
		pgobject.electricalcomponent.click();
		WebElement target1=pgobject.menu;
    }
    
    @Test(priority = 2)
    public void menu_products() throws Throwable {
    	
    	test=extent.createTest("TC_30_39_Elec_Comp");
		HomePage pgobject=PageFactory.initElements(driver, HomePage.class);
 	   List<WebElement> submenus=pgobject.electrical_submenus;
		
 		System.out.println("List of sub-menus for Electrical Components: ");
 		for(WebElement ele:submenus) {
 			System.out.println(ele.getText());
 			test.log(Status.INFO, ele.getText());
 		}
 		
 		for (int i = 0; i < submenus.size(); i++) {
             List<WebElement> currentSubmenus = pgobject.current_submenus;
             WebElement submenu = currentSubmenus.get(i);
             
             System.out.println("Clicking on sub-menu: " + submenu.getText());
             test.log(Status.INFO, submenu.getText());
             submenu.click();
                      
             driver.navigate().back();

             // Click main menu again to re-open sub-menu list
             WebElement mainMenu = pgobject.electricalcomponent;
             mainMenu.click();
         }

    }
}
