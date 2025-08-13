package com.CallTaxiService.cucumber.runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/com/CallTaxiService/cucumber/features",
glue={"com.CallTaxiService.cucumber.stepDefinitions","com.CallTaxiService.cucumber.hooks"},
plugin = {"pretty","junit:target/cucumber-reports/Cucumber.xml",
		 "pretty","html:target/cucumber-reports/Cucumber.html"},
//tags = ("@Tc1 or @Tc2 or @Tc3 or @Tc4 or @Tc5 or @Tc6 or @all_in_one_ServiceTestCase"))
tags=("@Tc1 or @Tc2 or @Tc3 or @Tc4 or @Tc5 or @Tc6 or @Tc7 or @Tc8"))


public class CucumberRunnerTests extends AbstractTestNGCucumberTests{
	
}
