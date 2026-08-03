package MHADA_Services_POM;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import utilities.WaitUtility;

public class RightToServicePOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// Variable

	@FindBy(xpath = "(//a[normalize-space()='MHADA SERVICES'])[1]")
	private WebElement MHADAService;

	@FindBy(xpath = "//p[normalize-space()='Right to Service']")
	private WebElement RTSService;

	@FindBy(xpath = "//h1[normalize-space()='Right to Service']")
	private WebElement rtsService;

	@FindBy(xpath = "//h1[normalize-space()='Application Tracking']")
	private WebElement applcationtracking;

	// @FindBy(xpath = "//div[@class='card-container']//div[2]") private WebElement
	// applicationTraacking ;

	@FindBy(xpath = "//input[@placeholder='Enter Application Number']")
	private WebElement enterApllicationTrackingNumber;

	@FindBy(xpath = "//button[@class='search-btn']")
	private WebElement searchBtn;
	
	@FindBy(xpath = "//button[@class='close-btn']") private WebElement closeBtn;

	// Constructor
	public RightToServicePOM(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);
	}
	// Methods

	public void clickOnMHADAService() {
		waitUtil.waitForElement(MHADAService);
		MHADAService.click();
		Reporter.log("Clicking On MHADA Service", true);

	}

	public void clickingOnRTSService() {
		waitUtil.waitForElement(RTSService);
		RTSService.click();
		Reporter.log("Clicking On Right To Service", true);
	}

	public void clickingOnrtsService() {
		waitUtil.waitForElement(rtsService);
		rtsService.click();
		Reporter.log("Clicking On Right To Service Inside RTS ", true);

	}

	public void scrollToBottomSlowly() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		long pageHeight = (Long) js.executeScript("return document.body.scrollHeight");

		for (int i = 0; i <= pageHeight; i += 300) {

			js.executeScript("window.scrollTo(0, arguments[0]);", i);

			Thread.sleep(500); // Slow scrolling
		}

		Reporter.log("Scrolled to Bottom", true);
	}

	public void navigateBack() throws InterruptedException {

		driver.navigate().back();

		Thread.sleep(3000);

		Reporter.log("Navigated Back", true);
	}

	public void clickOnApplicationTrackibng() {
		waitUtil.waitForElement(applcationtracking);
		applcationtracking.click();
		Reporter.log("Clicking On Application Tracking ", true);

	}

	public void enterApplicationTrackingNumber(String AplNumber) {
		waitUtil.waitForElement(enterApllicationTrackingNumber);
		enterApllicationTrackingNumber.sendKeys(AplNumber);
		Reporter.log("Entering Application tracking Number ", true);

	}

	public void clickingOnSearchBtn() {
		waitUtil.waitForElement(searchBtn);
		searchBtn.click();
		Reporter.log("Clicking On Search Button  ", true);
	}
	
	public void clickingOnClosePopup() {
		waitUtil.waitForElement(closeBtn);
		closeBtn.click();
		Reporter.log("Clicking On Closed Button  ", true);
	}
}
