package MHADA_SideNavigation_POM;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class AddForumPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// 1.Variable
	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='My Forums']")
	private WebElement myForum;

	@FindBy(xpath = "//span[normalize-space()='Add Forum']")
	private WebElement addFroum;

	@FindBy(xpath = "//*[name()='path' and contains(@class,'ng-tns-c17')]")
	private WebElement selectCategoryOption;

	@FindBy(xpath = "(//span[@class='mdc-list-item__primary-text'])[2]")
	private WebElement selectingCategory;

	@FindBy(xpath = "//textarea[@id='mat-input-0']")
	private WebElement forumQuestionEnglish;

	@FindBy(xpath = "//textarea[@id='mat-input-1']")
	private WebElement forumQuestionMarathi;

	@FindBy(xpath = "//angular-editor[@id='editor1']//div[@class='angular-editor-textarea']")
	private WebElement forumContentEnglish;

	@FindBy(xpath = "//angular-editor[@id='editor2']//div[@class='angular-editor-textarea']")
	private WebElement forumContentMarathi;

	@FindBy(xpath = "//button[@aria-label='Open calendar']//span[@class='mat-mdc-button-touch-target']")
	private WebElement clcikCalendar;

	@FindBy(xpath = "//button[@aria-current='date']")
	private WebElement selectTodayDate;

//	@FindBy(xpath = "//mat-icon[normalize-space()='add_circle']")

//	@FindBy(xpath = "//input[@id='FileInput']\)
//	private WebElement clickUploadImageIcon;

	@FindBy(xpath = "//input[@id='FileInput']")
	WebElement clickUploadImage;

	@FindBy(xpath = "//span[normalize-space()='Submit']")
	private WebElement submitButton;

	// .Constructors

	public AddForumPOM(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);
		waitUtil = new WaitUtility(driver);

		Reporter.log("Constructor Is Initilisize", true);
	}

	// Methods

	public void clickOnProfile() {
		waitUtil.waitForElement(profile);
		profile.click();
		Reporter.log("Clicking On Profile", true);
	}

	public void selectMyForumOption() {
		waitUtil.waitForElement(myForum);
		myForum.click();
		Reporter.log("Clicking On My Forum Form Side Navigation ", true);
	}

	public void clickingOnAddForum() {
		waitUtil.waitForElement(addFroum);
		addFroum.click();
		Reporter.log("Clicking On Add Forum", true);

	}

	public void clickingCategoryDropdown() {
		waitUtil.waitForElement(selectCategoryOption);
		selectCategoryOption.click();
		Reporter.log("Clicking on Category Dropdown", true);

	}

	public void selectingCategory() {
		waitUtil.waitForElement(selectingCategory);
		selectingCategory.click();
		Reporter.log("Selecting Category From Category Dropdown", true);

	}

	public void addForumQuestionEn() {

		waitUtil.waitForElement(forumQuestionEnglish);
		forumQuestionEnglish.sendKeys("How can I check the status of my MHADA housing application?");
		Reporter.log("Adding Forum Question English", true);

	}

	public void addForumQuestionMr() {

		waitUtil.waitForElement(forumQuestionMarathi);
		forumQuestionMarathi.sendKeys("मी माझ्या म्हाडा गृहयोजना अर्जाची स्थिती कशी तपासू शकतो?");
		Reporter.log("Adding Forum Question Marathi", true);
	}

	public void addForumContentEn() {
		waitUtil.waitForElement(forumContentEnglish);
		forumContentEnglish.sendKeys(
				"I have applied for the MHADA housing scheme and would like to know how to check my application status online. Please guide me through the process.");
		Reporter.log("Adding Forum Content English", true);

	}

	public void addForumContentMr() {
		waitUtil.waitForElement(forumContentMarathi);
		forumContentMarathi.sendKeys(
				"मी म्हाडा गृहयोजनेसाठी अर्ज केला आहे. माझ्या अर्जाची सद्यस्थिती ऑनलाइन कशी तपासायची याबद्दल कृपया मार्गदर्शन करा.");
		Reporter.log("Adding Forum Content Marathi", true);

	}

	public void clickingOnCalendar() {
		waitUtil.waitForElement(clcikCalendar);
		clcikCalendar.click();
		Reporter.log("Clicking On Calendar", true);

	}

	public void selectingDate() {
		waitUtil.waitForElement(selectTodayDate);
		selectTodayDate.click();
		Reporter.log("Selecting Todays Date ", true);

	}

	public void uploadImageForForum() {

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	        "arguments[0].style.display='block';",
	        clickUploadImage
	    );

	    clickUploadImage.sendKeys(
	        "C:\\Users\\ANKUSH\\Downloads\\900 x 600.jpg"
	    );

	    Reporter.log("Uploading Image For Forum", true);
	}

	public void clickOnSubmitButton() {

		waitUtil.waitForElement(submitButton);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click();", submitButton);

		Reporter.log("Clicking On Submit Button", true);

		System.out.println("Forum Added Successfully");
	}

}
