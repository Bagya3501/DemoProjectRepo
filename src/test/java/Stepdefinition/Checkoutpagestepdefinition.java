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
import pageobjects.Checkoutpage;
import pageobjects.Landingpage;
import pageobjects.Pageobjectmanager;
import utilis.testcontext;

public class Checkoutpagestepdefinition {
	//public WebDriver driver;
	//public String prdnam1;
	public String prdnam2;
	testcontext context;
	 Pageobjectmanager pageobjmanager;
	 Checkoutpage checkoutpage;
	public Checkoutpagestepdefinition(testcontext context) {
		this.context=context;
		checkoutpage=context.pageobjmanager.checkoutpage();
	}
	@Then("verify user has ability to add promocode and place the order")
	public void verify_user_has_ability_to_add_promocode_and_place_the_order() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		checkoutpage=context.pageobjmanager.checkoutpage();
		Assert.assertTrue(checkoutpage.verifypromocode());
		Assert.assertTrue(checkoutpage.placeorder());
	}
	

	@Then("^the user proceed to checkout and validate (.+) items in the chekout page$")
	public void the_user_proceed_to_checkout_and_validate_tom_items_in_the_chekout_page(String Keyword) 
	{
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		checkoutpage.checkout();
		checkoutpage.prdnamecheckpage().split("-")[0].trim();
		}
}
