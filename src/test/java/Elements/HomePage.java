package Elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage 
{
	
	@FindBy(xpath="//ul[@id='main-menu']//li/a[@class='has-submenu']")
	public List<WebElement> allmenus;
	
	@FindBy(xpath="//a[normalize-space()='Graphic Card Nvidia']")
	public WebElement featureProducts;
	
	@FindBy(xpath="//body[1]/div[1]/div[3]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/h1[1]")
	public WebElement priceoffeature;
	
	@FindBy(xpath="//a[@title='fancy dress']//img")
	public WebElement productImage;
	
	@FindBy(xpath="//h6[normalize-space()='Product Detail']")
	public WebElement productdetails;
	
	@FindBy(xpath="//div[@id='myCarousel-3']//span[@class='glyphicon glyphicon-chevron-right']")
	public WebElement product_rightArrow;
	
	@FindBy(xpath="//div[@id='myCarousel-3']//span[@class='glyphicon glyphicon-chevron-left'])")
	public WebElement product_leftArrow;
	
	
	//
	
	@FindBy(xpath="(//h6[normalize-space()='Hot products'])[1]")
	public WebElement hotProducts;
	
	@FindBy(xpath="//a[normalize-space()='Testing Item 1']")
	public WebElement hot_pname;
	
	@FindBy(xpath="//body[1]/div[1]/div[3]/div[3]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/h1[1]")
	public WebElement price_hot;
	
	@FindBy(xpath="//a[normalize-space()='TV LG 43 Inche']")
	public WebElement hot_productImage;
	
	@FindBy(xpath="//h1[normalize-space()='TV LG 43 Inche']")
	public WebElement hot_productname;
	
	@FindBy(xpath="//a[@href='#myCarousel']//span[@class='glyphicon glyphicon-chevron-right']")
	public WebElement hotproduct_rightArrow;
	
	@FindBy(xpath="//a[@href='#myCarousel']//span[@class='glyphicon glyphicon-chevron-left']")
	public WebElement hotproduct_leftArrow;
	
	//
	
	@FindBy(xpath="//div[@class='col-md-3 col-sm-5 margintop30']//h6[1]")
	public WebElement Low_MOQ;
	
	@FindBy(xpath="//div[@class='greyblock_border margintop30']//a[@title='test'][normalize-space()='test']")
	public  WebElement Low_Pname;
	
	@FindBy(xpath="//div[@class='greyblock_border margintop30']//div//h1[@class='prod_price']")
	public WebElement low_MOQ_price;
	
	@FindBy(xpath="//div[@class='greyblock_border margintop30']//img")
	public WebElement low_moq_Image;
	
	@FindBy(xpath="//h1[normalize-space()='Test']")
	public WebElement low_productname;
	
	@FindBy(xpath="//span[@class='glyphicon glyphicon-chevron-up']")
	public WebElement low_moq_upArrow;
	
	@FindBy(xpath="//span[@class='glyphicon glyphicon-chevron-down']")
	public WebElement low_moq_downArrow;
	
	
	
	@FindBy(xpath="//a[normalize-space()='Electrical components']")
	public WebElement electricalcomponent;
	
	@FindBy(xpath="//a[normalize-space()='Batteries']")
	public WebElement menu;
	
	
	
	@FindBy(xpath="//li[1]//ul[1]//li")
	public List<WebElement> electrical_submenus;
	
	@FindBy(xpath="//li[1]//ul[1]//li//a")
	public List<WebElement> current_submenus;
	

}
