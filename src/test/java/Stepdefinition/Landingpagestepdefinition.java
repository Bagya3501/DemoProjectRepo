package Stepdefinition;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.Landingpage;
import pageobjects.Pageobjectmanager;
import utilis.testcontext;

public class Landingpagestepdefinition {
	//public WebDriver driver;
	//public String prdnam1;
	public String prdnam2;
	testcontext context;
	 Pageobjectmanager pageobjmanager;
	 Landingpage landingpage;
	public Landingpagestepdefinition(testcontext context) {
		this.context=context;
		this.landingpage = context.pageobjmanager.landpage();
	}
	@Given("user is in Greekart page")
	public void user_is_in_greekart_page() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		//1context.driver= new ChromeDriver();
		//1context.driver.get("http://rahulshettyacademy.com/seleniumPractise/#/");
	Assert.assertTrue(landingpage.gettitle().contains("GreenKart"));
	}
	

	@When("^user search for the product with the keyword (.+) in the home page and extract the actual name$")
	public void user_search_for_the_product_with_the_keyword_in_the_home_page_and_extract_the_actual_name(String keyword) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		//Landingpage landingpage= new Landingpage(context.driver);
		//Landingpage landingpage = context.pageobjmanager.landpage();
		landingpage.search(keyword);
	    Thread.sleep(2000);
	     context.prdnam1 =landingpage.getproductname().split("-")[0].trim();
	    System.out.println(context.prdnam1);
	    }
	
	@When("the user add {string} quantity to the cart")
	public void the_user_add_quantity_to_the_cart(String quantity) {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		landingpage.increment(Integer.parseInt(quantity));
		landingpage.addingtocart();
	}
}

