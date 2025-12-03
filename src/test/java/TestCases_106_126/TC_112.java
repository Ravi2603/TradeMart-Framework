package TestCases_106_126;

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

public class TC_112 extends BaseClass1{

	
	@Test	
	public void submenu() {
		test = extent.createTest("Submenus");
		WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
		target.click();
		WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
		target1.click();
	}
	@Test (priority=1)
	public void Supplierinformation() {
		test = extent.createTest("Supplier information");
		driver.findElement(By.xpath("//a[normalize-space()='Mobile battery']")).click();
		
		WebElement supinfo=driver.findElement(By.xpath("//h4[normalize-space()='Supplier Information']"));
		Assert.assertEquals(supinfo.getText(), "Supplier Information");
		test.log(Status.INFO, supinfo.getText());
		
		WebElement compName=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[1]"));
		Assert.assertEquals(compName.getText(), "Company Name  :  NCT");
		test.log(Status.INFO, compName.getText());
		
		WebElement supName=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[2]"));
		Assert.assertEquals(supName.getText(), "Supplier Name  :  123435 878");
		test.log(Status.INFO, supName.getText());
		
		WebElement Count=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[3]"));
		Assert.assertEquals(Count.getText(), "Country  :  N/A");
		test.log(Status.INFO, Count.getText());
		
		WebElement state=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[4]"));
		Assert.assertEquals(state.getText(), "State  :  N/A");
		test.log(Status.INFO, state.getText());
		
		WebElement city=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[5]"));
		Assert.assertEquals(city.getText(), "City  :  N/A");
		test.log(Status.INFO, city.getText());
		
		WebElement website=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[6]"));
		Assert.assertEquals(website.getText(), "Supplier Website  :  http://www.ncrypted.net/");
		test.log(Status.INFO, website.getText());
		
		WebElement vSup=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[7]"));
		Assert.assertEquals(vSup.getText(), "Verified Supplier  :  Verified");
		test.log(Status.INFO, vSup.getText());
		
		WebElement cLogo=driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[8]"));
		Assert.assertEquals(cLogo.getText(), "Company Logo  :  ");
		test.log(Status.INFO, cLogo.getText());
	}


}
