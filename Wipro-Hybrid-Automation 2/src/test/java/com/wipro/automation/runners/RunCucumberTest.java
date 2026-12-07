package com.wipro.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.wipro.automation.stepdefinitions", "com.wipro.automation.hooks"},
        plugin = {"pretty", "html:target/cucumber-reports/cucumber.html",
                  "json:target/cucumber-reports/cucumber.json"},
        monochrome = true
)
public class RunCucumberTest extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
