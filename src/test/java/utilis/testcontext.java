package utilis;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import pageobjects.Pageobjectmanager;

public class testcontext {
	public WebDriver driver;
	public String prdnam1;
	public Pageobjectmanager pageobjmanager;
	public Basetest basetest;
	public Genericutils genericutils;
	public testcontext() throws IOException {
		basetest = new Basetest();
		pageobjmanager = new Pageobjectmanager(basetest.Webdrivermanager());
	genericutils = new Genericutils(basetest.Webdrivermanager());
	}
}
