package TestCases_1_70;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Utility.BaseClass1;

public class TC_52_58_ApparelandAccessories extends BaseClass1
{
	@Test	
	public void Menu() throws Throwable {
		test=extent.createTest("TC_52_58_ApparelandAccessories");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Apparel and Accessories']"));
		target.click();
		List<WebElement> submenus=driver.findElements(By.xpath("//li[4]//ul[1]//li"));
		System.out.println("List of sub-menus for Apparel and Accesiories: ");
		for(WebElement ele:submenus) {
			System.out.println(ele.getText());
		}	
		
		for (int i = 0; i < submenus.size(); i++) {
            List<WebElement> currentSubmenus = driver.findElements(By.xpath("//li[4]//ul[1]//li//a"));
            WebElement submenu = currentSubmenus.get(i);
            
            System.out.println("Clicking on sub-menu: " + submenu.getText());
            test.log(Status.INFO, submenu.getText());
            submenu.click();
                        
            driver.navigate().back();
            
            // Click main menu again to re-open sub-menu list
            WebElement mainMenu = driver.findElement(By.xpath("//a[normalize-space()='Apparel and Accessories']"));
            mainMenu.click();
        }
	}

}
