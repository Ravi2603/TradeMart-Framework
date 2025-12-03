package TestCases_1_70;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Utility.BaseClass1;

public class TC_64_Printing extends BaseClass1
{
	@Test	
	public void Menu() throws Throwable {
		test=extent.createTest("TC_64_Printing");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Printing']"));
		target.click();
		
		Thread.sleep(1000);
		WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='Textbooks']"));
		System.out.println("List of sub-menus for Printing: "+target1.getText());
		test.log(Status.INFO, target1.getText());
		target1.click();
		Thread.sleep(1000);
		
		
		driver.navigate().back();

	}
	
}	
	
	