package MHADA_SideNavigation_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class WebinarPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// Variable
	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;
	@FindBy(xpath = "//span[normalize-space()='Webinar']")
	private WebElement webinarOption;

	// Constructor
	public WebinarPOM(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);

	}

	// Methods
	public void clickOnProfile() {
		waitUtil.waitForElement(profile);

		profile.click();
		Reporter.log("Clicking On Profile", true);
	}

	public void clickOnWebinar() {
		waitUtil.waitForElement(webinarOption);
		webinarOption.click();
		Reporter.log("Clicking On Webinar From Side Navigation ", true);

	}

	public void scrollSlowlyTillEndOfPage() throws InterruptedException {
		waitUtil.scrollSlowlyTillEndOfPage();
		Reporter.log("Scrolling Page Till End of page", true);

	}

}