package TestCases_71_92;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_91 extends BaseClass1{

	@Test	
	public void signup() throws Throwable {
		test=extent.createTest("TC_91: Signup");
		driver.findElement(By.xpath("//a[normalize-space()='Sign up']")).click();
		
		driver.findElement(By.xpath("//div[@id='signup']//a[2]//img[1]")).click();
	}
		}

