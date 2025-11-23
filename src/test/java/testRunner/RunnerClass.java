package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "C:\\Users\\Aarti\\eclipse-workspace\\cucumberFrame\\src\\main\\resources\\FeatureFiles\\example1.feature",
		glue ="StepDefinition",
		plugin = {"pretty"}
		)








public class RunnerClass extends AbstractTestNGCucumberTests{
	

}
