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

public class TC_68_BodyCare extends BaseClass1
{
	
	@Test	
	public void Menu() throws Throwable {
		test=extent.createTest("TC_68_BodyCare");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Body care']"));
		target.click();
		
		WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='ASoaps']"));
		System.out.println("List of sub-menus for Body Care: "+target1.getText());
		test.log(Status.INFO, target1.getText());
		target1.click();
		
		
		driver.navigate().back();

	}

	}