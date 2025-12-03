package TestCases_1_70;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Utility.BaseClass1;

public class TC_65_Electronics extends BaseClass1
{
	
	
	@Test	
	public void Menu() throws Throwable {
		test=extent.createTest("TC_65_Electronics");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Electronics']"));
		target.click();
		
		Thread.sleep(1000);
		WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='LG AC 15 TON WIFI Model']"));
		System.out.println("List of sub-menus for Electronics: "+target1.getText());
		test.log(Status.INFO, target1.getText());
		target1.click();
		
		
		driver.navigate().back();

	}
	
}
	