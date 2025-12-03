package TestCases_1_70;

import java.time.Duration;
import java.util.List;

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

public class TC_63_Minerals extends BaseClass1
{
	

	@Test	
	public void Menu() throws Throwable {
		test=extent.createTest("TC_63_Minerals");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Minerals']"));
		target.click();
		
		Thread.sleep(1000);
		WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='Granite']"));
		System.out.println("List of sub-menus for Minerals: "+target1.getText());
		test.log(Status.INFO, target1.getText());
		target1.click();
		
		
		driver.navigate().back();
		

	}
}
