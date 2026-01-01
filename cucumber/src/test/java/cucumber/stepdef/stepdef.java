package cucumber.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdef {
	static WebDriver driver;
	
	@Given("^open the Chrome Browser$")
	public void openBrowser()
	{
		System.out.println("this is open browser method");
		System.setProperty("webdriver.chrome.driver","E:\\SeleniumTesting\\131\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
	}
	
	@And("^Pass the correct url$")
	public void enterURL()
	{
		System.out.println("Pass the correct url");
		driver.get("https://demo.guru99.com/test/newtours/index.php");
	}
	
	@When("^user pass user name as \"(.*)\"$")
	public void enterUserName(String uname)
	{
		System.out.println("user pass the user name");
		driver.findElement(By.name("userName")).sendKeys(uname);
	}
	
	@When("^user pass the password as \"(.*)\"$")
	public void enterPassword(String password)
	{
		System.out.println("user pass the password as");
		driver.findElement(By.name("password")).sendKeys(password);
	}
	
	@And("^user click on submit button$")
	public void clickSubmit()
	{
		System.out.println("user click on submit button");
		driver.findElement(By.name("submit")).click();
	}
	
	@Then("^Login Success page Display$")
	public void successPage()
	{
		System.out.println("User able to view success page");
	}
	
	@And("^user able to flight Booking$")
	public void flightBooking()
	{
		System.out.println("user able to select flight booking");
	}
}
