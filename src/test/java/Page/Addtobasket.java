package Page;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class Addtobasket {
	
	@FindBy (xpath="/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/div[5]/div[1]/form/div[2]/div[1]/div[2]/button/span") 
	WebElement AddtoBasket;
	@FindBy (xpath="/html/body/div[15]/div/div") 
	WebElement popup;
	@FindBy (xpath="/html/body/div[15]/div/div/div[2]/div/div[2]/div/div/a") 
	                	WebElement PayNow;
	@FindBy (xpath="/html/body/main/section/div[2]/div/section/div/div[1]/div[1]/div[2]/ul/li/div/div[2]/div[1]/a") 
	WebElement Check ;
	
	public Addtobasket() {
		 PageFactory.initElements(Config.driver,this);
	}
	
    public void clickAddToBasket() {
        AddtoBasket.click();
    }
    
    public void isPopupDisplayed() {
    	Config.attente(10);
        popup.isDisplayed();
    }
    
    public void clickPayNow() {
    	
        PayNow.click();
    }
    
    public void verifnameproduct(String productname) {
		Assert.assertEquals(productname, Check.getText());
		}
}
