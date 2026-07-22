package MHADA_SideNavigation_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class AboutUsPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// Variable
	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='About Us']")
	private WebElement sidenavigationAboutUS;

	@FindBy(xpath = "//span[normalize-space()='About MHADA']")
	private WebElement aboutMHADA;

	// Constructor
	public AboutUsPOM(WebDriver driver) {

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

	public void ClickOnAboutUs() {
		waitUtil.waitForElement(sidenavigationAboutUS);
		sidenavigationAboutUS.click();
		Reporter.log("Clicking on Side Navigation About Us", true);

	}

	public void ClickOnAboutMHADA() {
		waitUtil.waitForElement(aboutMHADA);
		aboutMHADA.click();
		Reporter.log("Clicking on Side Navigation aboutMHADA ", true);

	}

}
