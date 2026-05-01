package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.GamingSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefGamingSetup {
	
	@Given("the user is on the Gaming Setup page")
	public void the_user_is_on_the_gaming_setup_page() {
		Config.driver = new ChromeDriver();
		  Config.maximizewindow();
		  String url = "https://spacenet.tn/1390-setup-gaming";
		  Config.driver.get(url);
	}
	@When("the user clicks on a product {string}")
	public void the_user_clicks_on_a_product(String name) {
		GamingSetup P= new GamingSetup();
		P.clickProduct(name);
		
	   
	}
	@Then("the product page is displayed {string}")
	public void the_product_page_is_displayed(String productname) {
		GamingSetup P= new GamingSetup();
		P.verifmenu(productname);
		Config.fermeturewindow();
	}




}
