package TestCases_71_92;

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

public class TC_83 extends BaseClass1{

	@Test	
	public void search() throws Throwable {
		test=extent.createTest("TC_83: Search");
		driver.findElement(By.id("q")).sendKeys("iphone");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btn btn-default btn_red']")).click();
		Thread.sleep(2000);
		WebElement invalid=driver.findElement(By.xpath("//div[@id='ajresp']"));
		System.out.println(invalid.getText());
		test.log(Status.INFO, invalid.getText());
	}
	

}
	
