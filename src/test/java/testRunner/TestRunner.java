package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features ="Features",
                   glue={"stepDefinitions","hooks"},
                    plugin={"pretty","html:reports/myreport.html",
                            "rerun:target/rerun.txt"},
                    dryRun = false,
                    monochrome = true,
                    publish=true)


public class TestRunner extends AbstractTestNGCucumberTests {
}
