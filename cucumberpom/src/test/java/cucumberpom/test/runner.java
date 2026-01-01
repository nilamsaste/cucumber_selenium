package cucumberpom.test;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= {"src/test/resources/features"},glue= {"cucumberpom.stepdef"},plugin= {"pretty","html:target\\cucumberpom\\report\\mtreport.html"})
public class runner {

}
