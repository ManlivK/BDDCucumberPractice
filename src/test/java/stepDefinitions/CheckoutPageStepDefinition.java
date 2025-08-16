package stepDefinitions;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CheckoutPage;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class CheckoutPageStepDefinition{
	
	WebDriver driver;
	public String landingPageProductName;
	public String offerPageProductName;
	TestContextSetup textContextSetup;
	public CheckoutPage checkoutPage;
	
	
	public CheckoutPageStepDefinition(TestContextSetup textContextSetup)
	{
		this.textContextSetup=textContextSetup;
		this.checkoutPage=textContextSetup.pageObjectManager.getCheckoutPage();
	}
	
	@Then("Verify user has ability to enter promo code and place the order")
	public void verify_user_has_ability_enter_promo_code(){
		
		
		Assert.assertTrue(checkoutPage.VerifyPromoBtn());
		Assert.assertTrue(checkoutPage.VerifyPlaceOrder());
		
	}
	
	@Then("^User proceeds to Checkout and validate the  (.+) items in checkout page$")
	public void user_proceeds_to_checkout(String name){
		
		checkoutPage.CheckoutItems();
		
	}
}
