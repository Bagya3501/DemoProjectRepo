package pageobjects;

import org.openqa.selenium.WebDriver;

public class Pageobjectmanager {
	public WebDriver driver;
	public Landingpage landingpage;
	public offerpage offerpag;
	public Checkoutpage checkoutpage;
	
	public Pageobjectmanager(WebDriver driver) 
	{
		this.driver=driver;
	}

	public Landingpage landpage() {
		Landingpage landingpage= new Landingpage(driver);
		return landingpage;
	}
	public offerpage offpage() {
		offerpage offerpage=new offerpage(driver);
		return offerpage;
	}
	public Checkoutpage checkoutpage() {
		
		Checkoutpage checkoutpage = new Checkoutpage(driver);
		return checkoutpage;
		
	}
	
}
