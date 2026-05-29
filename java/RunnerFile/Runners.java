package RunnerFile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefinition"},
        plugin = {"pretty", "html:reports/cucumber.html"},
        monochrome = true
)

public class Runners extends AbstractTestNGCucumberTests {

}