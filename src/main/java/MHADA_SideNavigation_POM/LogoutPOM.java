package MHADA_SideNavigation_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class LogoutPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// Variable

	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='Logout']")
	private WebElement logout;

	// Constructor

	public LogoutPOM(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);
	}

	// Methods
	public void clickOnProfile() {
		waitUtil.waitForElement(profile);
		profile.click();
		Reporter.log("Clicking On Side Navigation Profile", true);
	}

	public void clickOnLogout() {
		waitUtil.waitForElement(logout);
		logout.click();
		Reporter.log("Clicking On Side Navigation => Logout ", true);
	}
}
