package MHADA_SideNavigation_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class MOM_POM {

	WebDriver driver;
	WaitUtility waitUtil;

	// variable
	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='MOM']")
	private WebElement momOption;

	// Constructor
	public MOM_POM(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);

	}

	// Methods
	public void clickOnProfile() {
		waitUtil.waitForElement(profile);
		Reporter.log("Clicking On Profile", true);
		profile.click();
	}

	public void clickOnMOM() {

		waitUtil.waitForElement(momOption);
		momOption.click();

		Reporter.log("Clicking On MOM", true);
	}
}
