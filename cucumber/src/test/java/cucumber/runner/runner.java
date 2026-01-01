package cucumber.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= {"src/test/resources/Features"},glue= {"cucumber.stepdef"},

plugin= {"pretty","html:target\\cucumber\\report\\mtreport.html"})
public class runner {

}
