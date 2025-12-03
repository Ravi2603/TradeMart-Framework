package TestCases_946_957;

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

public class TC_952 extends BaseClass1{

    @Test(priority = 1)
    public void submenu() throws InterruptedException {
    	test=extent.createTest("TC_952: Supplier Information");
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }
    
    @Test(priority = 2)
    public void information() {
    	driver.findElement(By.xpath("//a[normalize-space()='Test']")).click();
    	WebElement header = driver.findElement(By.xpath("//h4[normalize-space()='Supplier Information']"));
    	Assert.assertEquals(header.getText(), "Supplier Information");
    	test.log(Status.INFO,header.getText() );
    	
    	WebElement cName = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[1]"));
    	Assert.assertEquals(cName.getText(), "Company Name  :  1");
    	test.log(Status.INFO,cName.getText() );
    	
    	WebElement SupName = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[2]"));
    	Assert.assertEquals(SupName.getText(), "Supplier Name  :  Seller");
    	test.log(Status.INFO,SupName.getText() );
    	
    	WebElement country = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[3]"));
    	Assert.assertEquals(country.getText(), "Country  :  N/A");
    	test.log(Status.INFO,country.getText() );
    	
    	WebElement state = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[4]"));
    	Assert.assertEquals(state.getText(), "State  :  N/A");
    	test.log(Status.INFO,state.getText() );

    	
    	WebElement city = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[5]"));

    	Assert.assertEquals(city.getText(), "City  :  N/A");
    	test.log(Status.INFO,city.getText() );
    	
    	WebElement supWeb = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[6]"));
    	Assert.assertEquals(supWeb.getText(), "Supplier Website  :  http://www.thedreamproject.org/");
    	test.log(Status.INFO,supWeb.getText() );
    	
    	WebElement verfSup = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[7]"));

    	Assert.assertEquals(verfSup.getText(), "Verified Supplier  :  Verified");
    	test.log(Status.INFO,verfSup.getText() );
    	
    	WebElement logo = driver.findElement(By.xpath("//body/div[@class='page-wrap']/div[@class='container container_main']/div[@class='row']/div[contains(@class,'col-md-12')]/div[@class='col-md-12 newbuying-wrapper']/div[@class='row']/div[@class='col-md-8 col-sm-8 prodect-detail-wrapper']/div[@class='row']/div[@class='col-md-12 trade-info supply-info']/p[8]"));

    	Assert.assertEquals(logo.getText(), "Company Logo  :  ");
    	test.log(Status.INFO,logo.getText() );


    }
  
    
}
