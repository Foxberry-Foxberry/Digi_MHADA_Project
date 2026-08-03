package MHADA_Services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class HousingLotteryPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// variable
	@FindBy(xpath = "(//a[normalize-space()='MHADA SERVICES'])[1]")
	private WebElement MHADAService;

	@FindBy(xpath = "//p[normalize-space()='Housing Lottery']")
	private WebElement housingLottery;

	@FindBy(xpath = "//button[@class='action-btn']")
	private WebElement housingLotteryCheckStatus;

	@FindBy(xpath = "//input[@placeholder='Enter Application Number']")
	private WebElement enterHousingLotteryNumber;

	@FindBy(xpath = "//button[normalize-space()='Check Status']")
	private WebElement checkStatus;

	// Constructor

	public HousingLotteryPOM(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);
	}

	// Methods
	public void clickOnMhadaService() {

		waitUtil.waitForElement(MHADAService);
		MHADAService.click();
		Reporter.log("Clicking On MHADA Service", true);

	}

	public void clickOnHousingLotteryService() {

		waitUtil.waitForElement(housingLottery);
		housingLottery.click();
		Reporter.log("Clicking On housingLottery Service", true);

	}

	public void clickOnCheckHousingLotteryStatus() {
		waitUtil.waitForElement(housingLotteryCheckStatus);
		housingLotteryCheckStatus.click();
		Reporter.log("Clicking On housing Lottery Check Status Service", true);

	}

	public void enterHousingNumber(String housingNumber) {
		waitUtil.waitForElement(enterHousingLotteryNumber);
		enterHousingLotteryNumber.sendKeys(housingNumber);
		Reporter.log("Enter Housing Lottery Number", true);

	}

	public void checkStatus() {
		waitUtil.waitForElement(checkStatus);
		checkStatus.click();
		Reporter.log("checkStatus", true);

	}

}
