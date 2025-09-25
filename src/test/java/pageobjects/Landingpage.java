package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Landingpage {
	public WebDriver driver;
	
	public Landingpage(WebDriver driver) 
	{
		this.driver=driver;
	}
	By search=By.xpath("//input[@type='search']");
	By productname =By.cssSelector("h4.product-name");
	By addbtn = By.cssSelector("a.increment");
	By addtocartbtn = By.cssSelector(".product-action button");
	private By link=By.linkText("Top Deals");
	public void search(String name ) 
	{
		driver.findElement(search).sendKeys(name);
	}
	public String getproductname() {
		return driver.findElement(productname).getText();
	}
	public void topdealpage() {
		driver.findElement(link).click();
		}
	public String gettitle() {
return driver.getTitle();
	}
	public void increment(int quantity) {
		int i=quantity--;
		 while(i>0) {
			 driver.findElement(addbtn).click();
			 i--;
		 }
	 }
	 public void addingtocart() {
		 driver.findElement(addtocartbtn).click();
	 }
	
}
