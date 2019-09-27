package test_runners;

import cucumber.api.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;



    @RunWith(CucumberWithSerenity.class)
    @CucumberOptions(
            features="src/test/java/resources/features/",
            glue = "gherkin_definitions")

    public class TestRunner { }
