package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {
	
	protected WebDriver driver; 
	
	By logoutButton = By.linkText("Log Out");
	By loggedUser = By.cssSelector("p.smallText");
	By newAccount = By.linkText("Open New Account");
	By viewAccount = By.linkText("Accounts Overview");
	By fundTransfer = By.linkText("Transfer Funds");
	By findTransaction = By.linkText("Find Transactions");
	By updateProfile = By.linkText("Update Contact Info");
	By requestLoan = By.linkText("Request Loan");
	By billPayment = By.linkText("Bill Pay");
	
	
	public BasePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}


	public OpenAccountPage goToOpenNewAccount() {
		driver.findElement(newAccount).click();;
		return new OpenAccountPage(driver);
	}
	
	public DashboardPage goToDashboard() {
		driver.findElement(newAccount).click();;
		return new DashboardPage(driver);
	}
	
	public FundTransferPage goToTransferFund() {
		driver.findElement(newAccount).click();;
		return new FundTransferPage(driver);
	}
	
	public LoanRequestPage goToLoanRequest() {
		driver.findElement(newAccount).click();;
		return new LoanRequestPage(driver);
	}
	
	public UpdateContactPage goToUpdateProfile() {
		driver.findElement(newAccount).click();;
		return new UpdateContactPage(driver);
	}
	
	public FindTransactionPage goToFindTransaction() {
		driver.findElement(newAccount).click();;
		return new FindTransactionPage(driver);
	}
	
	public BillPaymentPage goToBillPayment() {
		driver.findElement(newAccount).click();;
		return new BillPaymentPage(driver);
	}
	
	public LoginPage userLogout() {
		driver.findElement(logoutButton).click();
		return new LoginPage(driver);
	}

}
