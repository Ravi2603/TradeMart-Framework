package TestCases_106_126;

import java.time.Duration;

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

public class TC_111  extends BaseClass1{
	
	@Test	
	public void submenu() {
		test = extent.createTest("Submenus");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
		target.click();
		WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
		target1.click();
	}
	@Test (priority=1)
	public void MinimumOrderQuantityhighttoLow() {
		test = extent.createTest("Minimum Order Quantity High to Low");
		WebElement dropdown=driver.findElement(By.xpath("//select[@id='psort']"));
		dropdown.click();
		Select sc=new Select(dropdown);
		sc.selectByValue("oh");
	}



}
