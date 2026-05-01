package Page;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;
public class HomePage {

	@FindBy (xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/div/span") 
	WebElement nammenu;
	@FindBy (xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li/a/span") 
	List<WebElement> menus;
	@FindBy (xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li[2]/div/ul/li[1]/div/ul/li/a/span") 
	List<WebElement> Submenus;
	@FindBy (xpath="/html/body/main/section/div[3]/div/div[2]/section/h1")
	WebElement verifname;
	
	
	public HomePage() {
		 PageFactory.initElements(Config.driver,this);
	 }
	
		
	public void mouseHoverOnMenu(String menuTitle) {
	    Actions action = new Actions(Config.driver);
	    action.moveToElement(nammenu).perform();
	}
	
	public void mouseHoverOnCategorie(String menuTitle , String subTitle) 
	{ Actions action = new Actions(Config.driver); 
	action.moveToElement(nammenu).perform(); 
	try 
	{ for(WebElement listMenu:menus) 
	{ 
		if(listMenu.getText().contains(menuTitle)) 
	{ action.moveToElement(listMenu).perform(); 
	for(WebElement subMenu:Submenus)
	{ if(subMenu.getText().contains(subTitle)) { subMenu.click(); } } } }
	}catch (Exception e) { // TODO: handle exception } }
	}
	}
	
	public void verifmenu(String productname) {
		Assert.assertEquals(productname, verifname.getText());
		}
	
		
	
	
	
	}

	


