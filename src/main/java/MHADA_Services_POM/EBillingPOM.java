package MHADA_Services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class EBillingPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// Variable
	@FindBy(xpath = "(//a[normalize-space()='MHADA SERVICES'])[1]")
	private WebElement MHADAService;

	@FindBy(xpath = "//p[normalize-space()='E-Billing']")
	private WebElement EBillingService;

	@FindBy(xpath = "//span[normalize-space()='Add New Consumer']")
	private WebElement addNewConsumerBtn;

	// Constructor
	
	
	public EBillingPOM (WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);
	}
	
	
	// Methods

}
