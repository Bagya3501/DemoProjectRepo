package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Checkoutpage {
	public WebDriver driver;
	
	public Checkoutpage(WebDriver driver) 
	{
		this.driver=driver;
	}
	By cart=By.cssSelector("[alt='Cart']");
	By checkoutbtn =By.xpath("//button[contains(text( ),'PROCEED TO CHECKOUT')]");
	By applybtn = By.cssSelector(".promoBtn");
	By placeorderbtn = By.xpath("//button[contains( text(),'Place Order')]");
	By prdnamecpage = By.cssSelector("#productCartTables > tbody > tr > td:nth-child(2) > p");
	public void checkout() {
		driver.findElement(cart).click();
		driver.findElement(checkoutbtn).click();
	}
	public Boolean verifypromocode() {
		return driver.findElement(applybtn).isDisplayed();
		
	}
	 public boolean placeorder() {
		 return driver.findElement(placeorderbtn).isDisplayed();
	 }
	 public String  prdnamecheckpage() {
		return driver.findElement(prdnamecpage).getText() ;
	 }
	
	
}
