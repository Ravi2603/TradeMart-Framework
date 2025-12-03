package TestCases_1_70;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Elements.Menus;
import Utility.BaseClass1;

public class TC_40_42_AutoParts extends BaseClass1
{
	
	 @Test
	    public void Menu() throws Exception {
	        test = extent.createTest("TC_40-42: AutoParts Menu Navigation");
	        Menus mobj=PageFactory	
	        		.initElements(driver, Menus.class);

	        WebElement target = mobj.Auto_component;
	        Actions action = new Actions(driver);
	        action.moveToElement(target).click().perform();
	        test.log(Status.INFO, "Submenu will be displayed");

	        List<WebElement> submenus = mobj.list_Auto_submenus;
	        System.out.println("List of sub-menus under Auto Parts:");
	        for (WebElement ele : submenus) {
	           test.log(Status.INFO, "Submenu list: "+ele.getText());
	        }

	        for (int i = 0; i < submenus.size(); i++) {
	            List<WebElement> currentSubmenus = mobj.auto_submenus;
	            WebElement submenu = currentSubmenus.get(i);
	            String submenuName = submenu.getText();

	            test.info("Clicking on sub-menu: " + submenuName);
	            submenu.click();
	            

	            driver.navigate().back();

	          

	            WebElement mainMenu =mobj.Auto_component;
	            action.moveToElement(mainMenu).click().perform();
	        }

	        test.pass("All submenus under Auto Parts & Accessories were clicked successfully!");
	    }

}
