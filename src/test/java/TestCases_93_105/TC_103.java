package TestCases_93_105;

import java.time.Duration;

//import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_103 extends BaseClass1{

	
	@Test	
	public void loginGmail() {
		test=extent.createTest("TC_103: Login through Gmail");
        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();

		driver.findElement(By.xpath("//a[@id='gplusbtn2']//img")).click();
		
		//Alert alt = driver.switchTo().alert();
		//alt.getText();
		
		//WebElement error=driver.findElement(By.xpath("//span[@class='x193iq5w xeuugli x13faqbe x1vvkbs x1xmvt09 x1lkfr7t x1lbecb7 xo1l8bm xi81zsa']"));
		
		//Assert.assertEquals(error.getText(), "The application is disabled");

		
	}
	

}
