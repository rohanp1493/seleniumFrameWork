package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.BaseUtils;

public class LoginPage extends BasePage {
	
	WebDriver driver ;
	By username = By.name("username");
	By password = By.name("password");
	By loginButton = By.cssSelector("input[type='submit']");
	
	
	
	
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
	}


	public DashboardPage userLogin(String userName, String userPassword) {
		BaseUtils.waitTillVisible(driver, username);
		driver.findElement(username).sendKeys(userName);
		driver.findElement(password).sendKeys(userPassword);
		driver.findElement(loginButton).click();
		return new DashboardPage(driver); 
	}

}
