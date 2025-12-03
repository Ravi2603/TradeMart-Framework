package TestCases_93_105;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_99 extends BaseClass1
{
	
	@Test	
	public void loginLinkedIn() {
		test=extent.createTest("TC_99: Login through LinkedIn with Blank Details");
        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();

		driver.findElement(By.xpath("//div[@id='login']//div[@class='modal-footer']//div//a[1]")).click();
		
		WebElement error=driver.findElement(By.xpath("//p[@class='message']"));
		
		//Assert.assertEquals(error.getText(), "The application is disabled");

		
	}
	

}
