package TestCases_93_105;

import java.time.Duration;

//import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_105 extends BaseClass1{

	@Test	
	public void loginGmail() {
		test=extent.createTest("TC_105: Login through Gmail");
        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();

		driver.findElement(By.xpath("//a[@id='gplusbtn2']//img")).click();
		
		//Alert alt = driver.switchTo().alert();
		//alt.accept();
		
	}
	

}
