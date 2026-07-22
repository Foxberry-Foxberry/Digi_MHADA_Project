package MHADA_SideNavigation_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class CitizenLoginPOM {
	WebDriver driver;
	WaitUtility waitUtil;

	// variable

	@FindBy(xpath = "//button[@class='secondary-btn']")
	private WebElement citizenLoginButton;

	@FindBy(xpath = "//input[@class='mobile-input ng-untouched ng-pristine ng-invalid']")
	private WebElement enterMobileNumber;

	@FindBy(xpath = "//button[@class='otp-btn']")
	private WebElement verifyButton;

	@FindBy(xpath = "//input[contains(@id,'otp_')]")
	private List<WebElement> otpBoxes;

	@FindBy(xpath = "//button[@class='verify-btn']")
	private WebElement verifyOTPButton;

	// Constructor
	public CitizenLoginPOM(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);
	}
	// Methods

	public void citizenLoginFlow(String MobileNumber, String OTP) throws InterruptedException {
		citizenLoginButton.click();
		enterMobileNumber.sendKeys(MobileNumber);
		verifyButton.click();
		enterOTP(OTP);
		verifyOTPButton.click();
	}

	public void clickOnCitizenLoginButton() {
		waitUtil.waitForElement(citizenLoginButton);
		citizenLoginButton.click();
		Reporter.log("Clicking On Citizen Login", true);

	}

	public void enterMobileNumber(String MobileNumber) {
		waitUtil.waitForElement(enterMobileNumber);
		enterMobileNumber.sendKeys(MobileNumber);
		Reporter.log("Entering Mobile Number", true);

	}

	public void clickVerifyButton() {
		waitUtil.waitForElement(verifyButton);
		verifyButton.click();
		Reporter.log("Click On Verify Button", true);

	}

	public void enterOTP(String otp) throws InterruptedException {
//		waitUtil.waitForElement(otpBoxes);
		Thread.sleep(4000);

		for (int i = 0; i < otp.length(); i++) {

			otpBoxes.get(i).sendKeys(String.valueOf(otp.charAt(i)));
		}
		Reporter.log("Entering OTP", true);
	}

	public void verifyOTP() {
		waitUtil.waitForElement(verifyOTPButton);
		verifyOTPButton.click();
		Reporter.log("Verify Mobile Number", true);
	}

}
