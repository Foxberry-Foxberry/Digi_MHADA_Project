package MHADA_SideNavigation_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class DigitalIDPOM {
	WebDriver driver;
	WaitUtility waitUtil;

	// variable

	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='Digital ID']")
	private WebElement digitalID;

	@FindBy(xpath = "//button[normalize-space()='ID Card']")
	private WebElement idCard;
	@FindBy(xpath = "//button[normalize-space()='QR Code']")
	private WebElement QRCode;

	// Constructor
	public DigitalIDPOM(WebDriver driver) {
		waitUtil = new WaitUtility(driver);
		PageFactory.initElements(driver, this);
		waitUtil = new WaitUtility(driver);
	}
	// Methods

	public void clickOnProfile() {
		waitUtil.waitForElement(profile);
		profile.click();
		Reporter.log("Clicking On Profile", true);

	}

	public void clickingOnDigitalIDFromNavigation() {
		waitUtil.waitForElement(digitalID);
		digitalID.click();
		Reporter.log("Clicking On Digital ID From Side Navigation ", true);
	}

	public void clickingOnidCard() throws InterruptedException {
		Thread.sleep(3000);
		waitUtil.waitForElement(idCard);
		idCard.click();

		Reporter.log("Clicking On Profile", true);

	}

	public void clickinOnQRCode() {
		waitUtil.waitForElement(QRCode);
		QRCode.click();
		Reporter.log("Clicking On QR Code", true);

	}

}
