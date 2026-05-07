package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		tags="",
		features = {"F:\\EclipseWorkspace-6102025\\CucumberBDDProject\\src\\test\\resources\\Features\\login.feature" },
		glue = {"StepDefination"},
		plugin = {"pretty","html:target/htmlreport.html"}
		)
public class Runner extends AbstractTestNGCucumberTests{

}
