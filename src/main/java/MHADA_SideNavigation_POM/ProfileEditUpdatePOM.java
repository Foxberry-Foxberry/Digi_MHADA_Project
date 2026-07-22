package MHADA_SideNavigation_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class ProfileEditUpdatePOM {
	WebDriver driver;
	WaitUtility waitUtil;

	// variables
	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='My profile']")
	private WebElement profileOption;

	@FindBy(xpath = "//img[@class='pencil-icon']")
	private WebElement editProfile;

	@FindBy(xpath = "//input[@name='name']")
	private WebElement fullName;

	@FindBy(xpath = "//input[@name='email']")
	private WebElement email;

	@FindBy(xpath = "//div[contains(@class,'mat-mdc-select-arrow')]")
	private WebElement boardOptions;

	@FindBy(xpath = "//span[@class='mdc-list-item__primary-text'][normalize-space()='Pune Board']")
	private WebElement selectPuneBoard;

	@FindBy(xpath = "//span[normalize-space()='UPDATE']")
	private WebElement updateButton;

	@FindBy(xpath = "//label[normalize-space()='Email Id']/preceding-sibling::button")
	private WebElement emailToggle;

	@FindBy(xpath = "//label[normalize-space()='SMS']/preceding-sibling::button")
	private WebElement smsToggle;

	@FindBy(xpath = "//label[normalize-space()='Push Notification']/preceding-sibling::button")
	private WebElement pushNotificationToggle;

	@FindBy(xpath = "//button[contains(@class,'preference-button')]")
	private List<WebElement> preferenceButtons;

	// Constructor
	public ProfileEditUpdatePOM(WebDriver driver) {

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

	public void selectProfileOptionFromNavigation() {
		waitUtil.waitForElement(profileOption);
		profileOption.click();
		Reporter.log("Clicking On Profile Option From Side Naviagation ", true);

	}

	public void clickingOnEditProfile() {
		waitUtil.waitForElement(editProfile);
		editProfile.click();
		Reporter.log("Clicking on Edit Profile", true);

	}

	public void updateFullName(String FullName) {
		waitUtil.waitForElement(fullName);
		fullName.clear();
		Reporter.log("Clear Full Name", true);
		fullName.sendKeys(FullName);
		Reporter.log("Updating Full Name", true);

	}

	public void updatingEmail(String Email) {
		waitUtil.waitForElement(email);
		email.clear();
		Reporter.log("Clear E Mail", true);
		email.sendKeys(Email);

	}

	public void clickingOnBoardDropdown() {
		waitUtil.waitForElement(boardOptions);
		boardOptions.click();
		Reporter.log("Clicking On Board Dropdown", true);

	}

	public void selectBoardOption() {
		waitUtil.waitForElement(selectPuneBoard);
		selectPuneBoard.click();
		Reporter.log("Selecting Pune Board", true);

	}

	public void clickingOnUpdatingProfile() {
		waitUtil.waitForElement(updateButton);
		updateButton.click();
		Reporter.log("Clicking On Update Button", true);

	}

	public void clickEmailToggle() {

		waitUtil.waitForElement(emailToggle);
		emailToggle.click();

		Reporter.log("Clicking Email Toggle", true);
	}

	public void clickSMSToggle() {

		waitUtil.waitForElement(smsToggle);
		smsToggle.click();

		Reporter.log("Clicking SMS Toggle", true);
	}

	public void clickPushNotificationToggle() {

		waitUtil.waitForElement(pushNotificationToggle);
		pushNotificationToggle.click();

		Reporter.log("Clicking Push Notification Toggle", true);
	}

	public void verifyAllPreferencesClickable() {

		for (WebElement preference : preferenceButtons) {

			waitUtil.waitForElement(preference);

			String preferenceName = preference.getText().trim();

			preference.click();

			Reporter.log("Clicked Preference : " + preferenceName, true);
		}
	}

}
