package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefHomePage {
	@Given("the user is on the home page")
	public void the_user_is_on_the_home_page() {
		Config.driver = new ChromeDriver();
		  Config.maximizewindow();
		  String url = "https://spacenet.tn/";
		  Config.driver.get(url);
	}
	@When("the user hovers over {string}")
	public void the_user_hovers_over(String menu) {
		HomePage P = new HomePage();
				P.mouseHoverOnMenu(menu);
			
		
	   
	}
	@When("the user hovers over the displayed {string} et the user clicks on a submenu {string}")
	public void the_user_hovers_over_the_displayed_et_the_user_clicks_on_a_submenu(String menu, String submenu) {
		HomePage P = new HomePage();
		P.mouseHoverOnCategorie(menu, submenu);
	}
	
	
	@Then("the user is redirected to the submenu page {string}")
	public void the_user_is_redirected_to_the_submenu_page(String prodname) {
		HomePage P = new HomePage();
		P.verifmenu(prodname);
		Config.fermeturewindow();
	}

}
