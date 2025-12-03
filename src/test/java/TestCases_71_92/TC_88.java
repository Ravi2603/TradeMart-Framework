package TestCases_71_92;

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

public class TC_88 extends BaseClass1{

	@Test	
	public void signup() throws Throwable {
		test=extent.createTest("TC_88: Signup");
		driver.findElement(By.xpath("//a[normalize-space()='Sign up']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("txt_email")).sendKeys("trademart012@yopmail.com");
		driver.findElement(By.id("txt_password")).sendKeys("ravi123");
		driver.findElement(By.id("txt_cpassword")).sendKeys("ravi123");
		WebElement copt=driver.findElement(By.id("country"));
		Select sc=new Select(copt);
		sc.selectByValue("4");
		
		WebElement sopt=driver.findElement(By.id("state"));
		sopt.click();
		Select sc1=new Select(sopt);
		sc1.selectByContainsVisibleText("Eastern Tutuila");
		
		WebElement ctopt=driver.findElement(By.id("city"));
		Select sc2=new Select(ctopt);
		sc2.selectByValue("4962");
		driver.findElement(By.xpath("//label[normalize-space()='Supplier']")).click();
		driver.findElement(By.id("firstName")).sendKeys("ravi");
		driver.findElement(By.id("lastName")).sendKeys("1234");
		driver.findElement(By.id("companyName")).sendKeys("TradeTech");
		driver.findElement(By.id("countryCode")).sendKeys("8888");
		driver.findElement(By.id("contactNo")).sendKeys("9988774455");
		//driver.findElement(By.className("recaptcha-checkbox-border")).click();
		
		driver.findElement(By.id("submitAddForm")).click();
	}
	
	
}
