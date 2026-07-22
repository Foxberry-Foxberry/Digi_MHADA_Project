package MHADA_SideNavigation_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class GroupsPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// Variable
	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='Groups']")
	private WebElement groupsOtions;

	@FindBy(xpath = "//label[normalize-space()='Testing Purpose']")
	WebElement testingPurposeGroup;

	// Accept Button
	@FindBy(xpath = "//mat-list[4]//mat-list-item[1]//span[1]//span[1]//div[1]//div[2]//div[1]")
	WebElement acceptBtn;

	@FindBy(xpath = "//label[normalize-space()='Testing Purpose']")
	WebElement openTestingGroup;

	// Description
	@FindBy(xpath = "//label[@class='mat-mdc-tooltip-trigger last-msg pointer font-normal']")
	WebElement groupInfo;

	// Back / Exit button
	@FindBy(xpath = "//div[@class='exit-group font-small ng-star-inserted']")
	WebElement exitGroupBtn;

	// Constructor
	public GroupsPOM(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);

	}

	// Methods

	public void clickOnProfile() {

	    waitUtil.waitForElement(profile);

	    try {
	        Thread.sleep(5000); // Login नंतर page load होण्यासाठी
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }

	    profile.click();

	    System.out.println("Profile Clicked");

	    Reporter.log("Clicking On Profile", true);
	}

	public void clickOnGroups() {

	    waitUtil.waitForElement(groupsOtions);

	    groupsOtions.click();

	    Reporter.log("Clicking On Groups From Side Navigation", true);
	}

	public void clickTestingGroup() {

	    waitUtil.waitForElement(testingPurposeGroup);

	    testingPurposeGroup.click();

	    Reporter.log("Clicking On Testing Groups", true);
	}

	public void acceptgroup() {

	    waitUtil.waitForElement(acceptBtn);

	    acceptBtn.click();

	    Reporter.log("Accepting Testing Groups", true);
	}

	public void openGroup() {

	    waitUtil.waitForElement(openTestingGroup);

	    openTestingGroup.click();

	    Reporter.log("Click On Testing Group", true);
	}

	public void clickOnGroupInfo() {

	    waitUtil.waitForElement(groupInfo);

	    groupInfo.click();

	    Reporter.log("Click On Group Info", true);
	}

	public void exitGroup() {

	    waitUtil.waitForElement(exitGroupBtn);

	    exitGroupBtn.click();

	    Reporter.log("Click On Exit Group", true);
	}
}
