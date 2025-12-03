/*System should display below mentioned fileds
1. Search Product
2. Search Seller
3. Search Buying Requirement
*/
package TestCases_71_92;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_81 extends BaseClass1 {

	@Test	
	public void search() {
		test=extent.createTest("TC_81");
		driver.findElement(By.id("by")).click();
	}
	
	
	
}
