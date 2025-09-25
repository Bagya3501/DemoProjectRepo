package utilis;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Basetest {
	public WebDriver driver;
public WebDriver Webdrivermanager() throws IOException
{
	
	FileInputStream ipstr = new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//global.properties");
	Properties prop = new Properties();
	prop.load(ipstr);
	String url=prop.getProperty("QAurl");
	String browserdef = prop.getProperty("browser");
	String browsermaven = System.getProperty("browser");// get thr broser value at the runtime from treminal or command prompt
	// ternary operantor
	String browser =  browsermaven!=null ? browsermaven : browserdef;

if(driver==null) {
	
	if(browser.equalsIgnoreCase("chrome")) {
		driver= new ChromeDriver();	
	}
	if(browser.equalsIgnoreCase("firefox")) {
		driver = new FirefoxDriver();
	}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(url);
}

	return driver;
	
}

}
