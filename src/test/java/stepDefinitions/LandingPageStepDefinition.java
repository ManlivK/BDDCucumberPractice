package stepDefinitions;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class LandingPageStepDefinition{
	
	WebDriver driver;
	public String landingPageProductName;
	public String offerPageProductName;
	TestContextSetup textContextSetup;
	LandingPage landingPage;
	public LandingPageStepDefinition(TestContextSetup textContextSetup)
	{
		this.textContextSetup=textContextSetup;
		this.landingPage = textContextSetup.pageObjectManager.getLandingPage();
	}
	
	@Given("User is on GreenCart Landing Page")
	public void user_is_on_green_cart_landing_page() {
		/*ChromeOptions options = new ChromeOptions();
		System.setProperty("webdriver.chrome.driver", "src\\resources\\chromedriver.exe");
		options.addArguments("--remote-allow-origins=*");
		textContextSetup.driver = new ChromeDriver(options);
		textContextSetup.driver.manage().window().maximize();
		textContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");*/
		
		
		Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));
	}
	
	
	@When("^User searched with shortname (.+) extracted actual name of product$")
	public void user_searched_with_shortname_extracted_actual_name_of_product(String shortName) throws InterruptedException {
		
		landingPage.searchItem(shortName);
		//textContextSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
		Thread.sleep(2000);
		textContextSetup.landingPageProductName=landingPage.getProductName().split("-")[0].trim();
		System.out.println(textContextSetup.landingPageProductName + " is extracted from Home Page");	
		
	}
	
	@Then("^Added (.+) items of the selected product to cart$")
	public void Added_items_product(String quantity)
	{
		landingPage.incrementQuantity(Integer.parseInt(quantity));
		landingPage.addToCart();
	}
	
}
