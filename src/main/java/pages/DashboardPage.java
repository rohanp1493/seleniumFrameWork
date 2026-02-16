package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
	
	private WebDriver driver;
	
	By logoutButton = By.linkText("Log Out");
	By loggedUser = By.cssSelector("p.smallText");
	By newAccount = By.linkText("Open New Account");
	By viewAccount = By.linkText("Accounts Overview");
	By fundTransfer = By.linkText("Transfer Funds");
	By findTransaction = By.linkText("Find Transactions");
	By updateProfile = By.linkText("Update Contact Info");
	By requestLoan = By.linkText("Request Loan");
	
	public DashboardPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
	}
	
	public boolean isUserLoggedIn() {
		return driver.findElement(loggedUser).isDisplayed();
		
		
	}
	
	public OpenAccountPage openNewAccount() {
		driver.findElement(newAccount);
		return new OpenAccountPage(driver);
	}



}
