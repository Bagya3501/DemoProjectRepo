package Stepdefinition;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.Landingpage;
import pageobjects.Pageobjectmanager;
import pageobjects.offerpage;
import utilis.testcontext;

public class offerpagestepdefinition {
	public String prdnam1;
	public String prdnam2;
	
	testcontext context;
	public Pageobjectmanager pageobjmanager;
	public offerpagestepdefinition(testcontext context) {
		this.context=context;
	}
	

	@Then("^user search with the same key word (.+) in the offer page$")
	public void user_search_with_the_same_key_word_in_the_offer_page(String keyword) {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		switchtopage();
		/*Set<String> S1= context.driver.getWindowHandles();
		Iterator<String> i1 = S1.iterator();
		String Parentwindow = i1.next();
		String Childwindow = i1.next();
		context.driver.switchTo().window(Childwindow);*/
		//offerpage offerpag=new offerpage(context.driver);
		offerpage offerpage = context.pageobjmanager.offpage();
		offerpage.seroffer(keyword);
		//context.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(keyword);
		prdnam2 =offerpage.gettingtext();
		//prdnam2 =context.driver.findElement(By.cssSelector("tr td:first-child")).getText();	
	}
	
	public void switchtopage() {
		//Landingpage landingpag=new Landingpage(context.driver);
		Landingpage landingpage = context.pageobjmanager.landpage();
		landingpage.topdealpage();
		//context.driver.findElement(By.linkText("Top Deals")).click();
		/*Set<String> S1= context.driver.getWindowHandles();
		Iterator<String> i1 = S1.iterator();
		String Parentwindow = i1.next();
		String Childwindow = i1.next();
		context.driver.switchTo().window(Childwindow);*/
	context.genericutils.Switchwindows();
	}
	
	@Then("check the product exist")
	public void check_the_product_exist() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		Assert.assertEquals(context.prdnam1, prdnam2);
		
	}
}

