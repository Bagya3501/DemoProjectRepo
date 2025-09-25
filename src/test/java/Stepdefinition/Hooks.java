package Stepdefinition;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utilis.testcontext;

public class Hooks {
	public testcontext context;
	public Hooks(testcontext context) {
		this.context=context;
	}
@After
	public void closingbrowser() throws IOException {
		context.basetest.Webdrivermanager().quit();
	}
@AfterStep
public void addscreenshot(Scenario scenario) throws IOException {
	WebDriver driver=context.basetest.Webdrivermanager();
	if(scenario.isFailed()) {
		File sourcefile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		byte[]  filecontent = FileUtils.readFileToByteArray(sourcefile);
		scenario.attach(filecontent, "image/png", "screensho");
		
	}
}
}
