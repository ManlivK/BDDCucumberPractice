package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.TestContextSetup;

public class OfferPageStepDefinition{
	
	WebDriver driver;
	public String landingPageProductName;
	public String offerPageProductName;
	TestContextSetup textContextSetup;
	public OfferPageStepDefinition(TestContextSetup textContextSetup)
	{
		this.textContextSetup=textContextSetup;
	}
	
	@Then("^User searched for (.+) shortname in offers page$")
	public void user_searched_for_same_shortname_in_offers_page(String shortName) throws InterruptedException {
		
		switchToOffersPage();
		OffersPage offersPage = textContextSetup.pageObjectManager.getOffersPage();
		offersPage.searchItem(shortName);
	    Thread.sleep(2000);
	    offerPageProductName=offersPage.getProductName();
	 }
	
	public void switchToOffersPage(){
		LandingPage landingPage = textContextSetup.pageObjectManager.getLandingPage();
		landingPage.selectTopDealsPage();
		textContextSetup.genericUtils.SwitchWindowToChild();
	}
	
	@And("Validate product name in offers page matches with landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page(){
		
		Assert.assertEquals(textContextSetup.landingPageProductName, offerPageProductName);
		System.out.println(offerPageProductName + " is extracted from Offer Page");	
		
	}
	
}
