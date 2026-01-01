package cucumberpom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginpage {

	static WebDriver driver;
	
	@FindBy(name="userName")
	WebElement un;
	
	@FindBy(name="password")
	WebElement ps;
	
	@FindBy(name="submit")
	WebElement login;
	
	public loginpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void enterUsername(String userName)
	{
		un.sendKeys(userName);
	}
	public void enterPassword(String passWord)
	{
		ps.sendKeys(passWord);
	}
	public void loginButton()
	{
		login.click();
	}
	
}
