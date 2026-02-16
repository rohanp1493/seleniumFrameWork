package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import utils.BaseUtils;

public class OpenAccountPage extends BasePage {
	
	WebDriver driver;
	
	By pageTitle = By.xpath("//h1[contains(text(),'Open New Account')]");
	By accountType = By.id("type");
	By accountFrom = By.id("fromAccountId");
	By submitButton = By.cssSelector("input[class='button']");
	By confirmationMsg =  By.xpath("//p[.='Congratulations, your account is now open.']");
	


	public OpenAccountPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
	}


	public String getPageTitle() {
		BaseUtils.waitTillVisible(driver, pageTitle);
		String title = driver.findElement(pageTitle).getText();
		return title;
	}
	
	
	public OpenAccountPage accountType(String type) {
		new Select(driver.findElement(accountType)).selectByVisibleText(type);
		return this;
	}
	
	
	public OpenAccountPage accountFrom(String account) {
		new Select(driver.findElement(accountFrom)).selectByVisibleText(account);
		return this;
	}
	
	
	public OpenAccountPage clickSubmit() {
		driver.findElement(submitButton);
		return this;
		}
	
	
	public OpenAccountPage confirmationMessage() {
		driver.findElement(confirmationMsg);
		return this;
		} 
	
	
}
