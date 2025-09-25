package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class offerpage {
	public WebDriver driver;
	public offerpage(WebDriver driver) {
		this.driver=driver;
	}
 private By searchoffer = By.xpath("//input[@type='search']");
private By prdnameinoffer = By.cssSelector("tr td:first-child");
public void seroffer(String word) {
	driver.findElement(searchoffer).sendKeys(word);
}
public  String gettingtext() {
	return driver.findElement(prdnameinoffer).getText();
}

}
