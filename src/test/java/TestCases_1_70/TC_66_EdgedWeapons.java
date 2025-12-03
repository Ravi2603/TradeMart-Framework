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

public class TC_66_EdgedWeapons extends BaseClass1
{
	

	@Test	
	public void Menu() throws Throwable {
		test=extent.createTest("TC_66_EdgedWeapons");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Edged Weapons']"));
		target.click();

		WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='Knives']"));
		System.out.println("List of sub-menus for Edged Weapons: "+target1.getText());
		test.log(Status.INFO, target1.getText());
		target1.click();
		
		driver.navigate().back();

	}
	
}	