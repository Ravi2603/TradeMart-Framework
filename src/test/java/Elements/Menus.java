package Elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Menus {
	
	//Electrical components
	
	@FindBy(xpath="//a[normalize-space()='Electrical components']")
	public WebElement electricalcomponent;
	
	@FindBy(xpath="//li[1]//ul[1]//li")
	public WebElement list_ele_submenus;
	
	@FindBy(xpath="//li[1]//ul[1]//li//a")
	public WebElement ele_submenus;
	
	
	//Autoparts and accesories
	
	@FindBy(xpath="//a[normalize-space()='Autoparts and accesories']")
	public WebElement Auto_component;
	
	@FindBy(xpath="//a[contains(text(),'Auto')]/following-sibling::ul//li//a")
	public List<WebElement> list_Auto_submenus;
	
	@FindBy(xpath="//a[contains(text(),'Auto')]/following-sibling::ul//li//a")
	public List<WebElement> auto_submenus;
	

	
	
	//Computer parts
	
	@FindBy(xpath="//a[normalize-space()='Computer parts']")
	public WebElement comp_component;
	
	@FindBy(xpath="//li[3]//ul[1]//li")
	public WebElement list_comp_submenus;
	
	@FindBy(xpath="//li[3]//ul[1]//li//a")
	public WebElement comp_submenus;
	
	
	//Apparel and Accessories
	
	@FindBy(xpath="//a[normalize-space()='Apparel and Accessories']")
	public WebElement App_component;
	
	@FindBy(xpath="//li[4]//ul[1]//li")
	public WebElement list_App_submenus;
	
	@FindBy(xpath="//li[4]//ul[1]//li//a")
	public WebElement app_submenus;
	
	
	
	//Bags and Shoes
	
	@FindBy(xpath="//a[normalize-space()='Bags and Shoes']")
	public WebElement bag_component;
	
	@FindBy(xpath="//li[2]//ul[1]//li")
	public WebElement list_bag_submenus;
	
	@FindBy(xpath="//li[2]//ul[1]//li//a")
	public WebElement bag_submenus;
	
	
	//Drilling and Completions
	@FindBy(xpath="//a[normalize-space()='Drilling and Completions']")
	public WebElement drilling_menu;
	
	@FindBy(xpath="//a[normalize-space()='Drill Bits']")
	public WebElement drillbit_submenus;
	
	
	//Minerals
	@FindBy(xpath="//a[normalize-space()='Minerals']")
	public WebElement minerals_component;
	
	@FindBy(xpath="//a[normalize-space()='Granite']")
	public WebElement granite_submenus;
	
	//Printing
	@FindBy(xpath="//a[normalize-space()='Printing']")
	public WebElement printing_menu;
	
	@FindBy(xpath="//a[normalize-space()='Textbooks']")
	public WebElement textbooks_submenus;
	
	
	
	//Electronics
	@FindBy(xpath="//a[normalize-space()='Electronics']")
	public WebElement Electronics_menu;
	
	@FindBy(xpath="//a[normalize-space()='LG AC 15 TON WIFI Model']")
	public WebElement LG_submenus;
	
	
	//Edged Weapons
	@FindBy(xpath="//a[normalize-space()='Edged Weapons']")
	public WebElement drill_componentEdge_menu;
	
	@FindBy(xpath="//a[normalize-space()='Knives']")
	public WebElement knives_submenus;
	
	
	//MI MOBILES
	@FindBy(xpath="//a[normalize-space()='MI MOBILES']")
	public WebElement mobiles_menu;
	
	@FindBy(xpath="//a[normalize-space()='Note1 to 10']")
	public WebElement note1to10_submenus;
	
	
	
	//Body care
	@FindBy(xpath="//a[normalize-space()='Body care']")
	public WebElement bodycare_menu;
	
	@FindBy(xpath="//a[normalize-space()='ASoaps']")
	public WebElement Asoaps_submenus;
	
	
	
	//123
	@FindBy(xpath="//a[normalize-space()='123']")
	public WebElement menu_123;
	
	@FindBy(xpath="//li[13]//ul[1]//li")
	public WebElement list_submenus;
	
	@FindBy(xpath="//li[13]//ul[1]//li//a")
	public WebElement submenus_123;

}
