package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.Addtobasket;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefAddtobasket {
	@Given("the product page is displayed")
	public void the_product_page_is_displayed() {
		Config.driver = new ChromeDriver();
		  Config.maximizewindow();
		  String url = "https://spacenet.tn/aspirateur/68244-aspirateur-2en1-injecteur-extracteur-karcher-se5100-1400w-jaune.html";
		  Config.driver.get(url);
	}
	@When("the user clicks on Add to cart")
	public void the_user_clicks_on_add_to_cart() {
	   Addtobasket Add= new Addtobasket();
	   Add.clickAddToBasket();
	}
	@When("the user proceeds to checkout")
	public void the_user_proceeds_to_checkout() {
		Addtobasket Add= new Addtobasket();
		Add.isPopupDisplayed();
		Add.clickPayNow();
	}
	@Then("the product should appear in the cart {string}")
	public void the_product_should_appear_in_the_cart(String prodname) {
		Addtobasket Add= new Addtobasket();
		Add.verifnameproduct(prodname);
		Config.fermeturewindow();
	}
}
