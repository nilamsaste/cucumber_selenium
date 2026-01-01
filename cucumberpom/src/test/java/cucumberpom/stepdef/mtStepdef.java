package cucumberpom.stepdef;

import java.util.logging.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import cucumberpom.pages.loginpage;
import cucumberpom.utilities.common;
//import io.cucumber.core.logging.Logger;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class mtStepdef {

	static Logger log=Logger.getLogger(mtStepdef.class.getName());
	
	@Given("^open the Chrome Browser$")
	public void openBrowser()
	{
		log.info("this is open browser method");
		System.setProperty("webdriver.chrome.driver","E:\\SeleniumTesting\\131\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		common.driver=new ChromeDriver();
	}
	
	@And("^Pass the correct url$")
	public void enterURL()
	{
		log.info("Pass the correct url");
		common.driver.get("https://demo.guru99.com/test/newtours/index.php");
	}
	
	@When("^user pass user name as \"(.*)\"$")
	public void enterUserName(String uname)
	{
		loginpage lp=PageFactory.initElements(common.driver,loginpage.class);
		
		log.info("user pass the user name");
		//common.driver.findElement(By.name("userName")).sendKeys(uname);
		
		lp.enterUsername(uname);
	}
	
	@When("^user pass the password as \"(.*)\"$")
	public void enterPassword(String password)
	{
		loginpage lp=PageFactory.initElements(common.driver,loginpage.class);
		
		log.info("user pass the password as");
		//common.driver.findElement(By.name("password")).sendKeys(password);
		lp.enterPassword(password);
	}
	
	@And("^user click on submit button$")
	public void clickSubmit()
	{
		loginpage lp=PageFactory.initElements(common.driver,loginpage.class);
		
		log.info("user click on submit button");
		//common.driver.findElement(By.name("submit")).click();
		lp.loginButton();
	}
	
	@Then("^Login Success page Display$")
	public void successPage()
	{
		log.info("User able to view success page");
	}
	
	@And("^user able to flight Booking$")
	public void flightBooking()
	{
		log.info("user able to select flight booking");
	}
}
