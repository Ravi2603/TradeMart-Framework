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

public class TC_76 extends BaseClass1{
	

	@Test	
	public void SubScribeNewsletter() {
		test=extent.createTest("TC_76:");
		
		driver.findElement(By.xpath("//input[@id='sub_email']")).sendKeys("raviteja123@gmailcom");
		driver.findElement(By.xpath("//input[@value='Subscribe Newsletter']")).click();		
	}
	


}
