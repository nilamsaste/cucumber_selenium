package cumber.datadriven.stepdef;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdef {
WebDriver driver;
	
	@Given("open the chrome browser")
	public void openBrowser()
	{
		System.out.println("this is open browser method");
		System.setProperty("webdriver.chrome.driver","E:\\SeleniumTesting\\131\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
	}
	
	@And("pass the correct url")
	public void enterURL()
	{
		System.out.println("Pass the correct url");
		driver.get("https://demo.guru99.com/test/newtours/index.php");
	}
	@When("user pass the correct credentials as username {string} and password {string}")
	public void enterDetails(String un,String ps)
	{
		driver.findElement(By.name("userName")).sendKeys(un);
		driver.findElement(By.name("password")).sendKeys(ps);
		
	}
	
	@And("user click on submit button")
	public void clickSubmit()
	{
		System.out.println("user click on submit button");
		driver.findElement(By.name("submit")).click();
	}
	
	@Then("login success page display")
	public void successPage()
	{
		System.out.println("User able to view success page");
	}
	
	@And("user able to flight booking")
	public void flightBooking()
	{
		System.out.println("user able to select flight booking");
	}
}
