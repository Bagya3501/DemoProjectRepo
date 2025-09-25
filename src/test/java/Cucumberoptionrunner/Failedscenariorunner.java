package Cucumberoptionrunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="@target/Failed-scenarios.txt",glue="Stepdefinition",monochrome=true,
plugin= {"pretty","html:target/Cucumberhtmlreport.html","json:target/cucumberjsonrepot.json",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})
public class Failedscenariorunner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios(){
		return super.scenarios();
	}
}
