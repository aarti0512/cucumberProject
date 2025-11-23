package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Aarti\\eclipse-workspace\\cucumberFrame\\src\\main\\resources\\FeatureFiles\\bigbasket.feature", 
glue = {"stepDefination"})

public class Runner {
	
	

}