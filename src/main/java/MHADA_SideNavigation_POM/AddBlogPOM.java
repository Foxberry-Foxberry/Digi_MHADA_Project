package MHADA_SideNavigation_POM;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class AddBlogPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// 1 variables

	@FindBy(xpath = "//span[normalize-space()='English']")
	private WebElement Selectlanguage;

	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='My Blogs']")
	private WebElement myBlog;

	@FindBy(xpath = "//span[normalize-space()='Add Blog']") // span[normalize-space()='Add Blog']
	private WebElement addNewBlog;

	@FindBy(xpath = "//div[@id='mat-select-value-1']")
	private WebElement selectCategoty;

	@FindBy(xpath = "//mat-option[@id='mat-option-0']")
	private WebElement CategoryHousing;

	@FindBy(xpath = "//textarea[@id='mat-input-0']")
	private WebElement addBlogTitleEng;

	@FindBy(xpath = "//textarea[@id='mat-input-1']")
	private WebElement addBlogTitleMarathi;

	@FindBy(xpath = "//textarea[@id='mat-input-2']")
	private WebElement blogDescriptionEnglish;

	@FindBy(xpath = "//textarea[@id='mat-input-3']")
	private WebElement blogDescriptionMarathi;

	@FindBy(xpath = "//div[@class='angular-editor-wrapper show-placeholder']//div[@class='angular-editor-textarea']")
	private WebElement blogContentEnglish;

	@FindBy(xpath = "//span[normalize-space()='Enter blog content in Marathi']")

	private WebElement blogContentMarathi;

	@FindBy(xpath = "//button[@aria-label='Open calendar']//span[@class='mat-mdc-button-touch-target']")

	private WebElement ClickCalendar;

	@FindBy(xpath = "//button[@aria-current='date']")
	private WebElement selectDate;

	@FindBy(xpath = "//input[@id='FileInput']")
	private WebElement clickUploadImageIcon;

//	@FindBy(xpath = "//span[normalize-space()='Submit']")
//	private WebElement SubmitButton;

	@FindBy(xpath = "//button[@color='primary']//span[normalize-space()='Submit']/ancestor::button")
	private WebElement submitButton;

	// 2.Constructor
	public AddBlogPOM(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		waitUtil = new WaitUtility(driver);

	}

	// 3.Methods

	public void clickOnProfile() {
		waitUtil.waitForElement(profile);
		Reporter.log("Clicking On Profile", true);
		profile.click();

	}

	public void selectMyBlogOption() {
		waitUtil.waitForElement(myBlog);
		Reporter.log("Selecting My Blog Option From Side navigation ", true);
		myBlog.click();

	}

	public void createNewBlog() {
		waitUtil.waitForElement(addNewBlog);
		Reporter.log("Clicking On New Blog", true);
		addNewBlog.click();

	}

	public void selectCategoryDropdown() {
		waitUtil.waitForElement(selectCategoty);
		Reporter.log("Clicking On Select Category", true);
		selectCategoty.click();

	}

	public void selectingCategory() {
//		Select select = new Select(CategoryHousing);
		waitUtil.waitForElement(CategoryHousing);
		Reporter.log("Selecting Housing Category", true);
		CategoryHousing.click();

	}

	public void addBlogTitleEn() {
		waitUtil.waitForElement(addBlogTitleEng);
		Reporter.log("Adding Blog Title in English ", true);
		addBlogTitleEng.sendKeys("MHADA Citizen Services and Housing Schemes");

	}

	public void addBlogTitleMR() {
		waitUtil.waitForElement(addBlogTitleMarathi);
		Reporter.log("Adding Blog Title In Marathi", true);
		addBlogTitleMarathi.sendKeys("म्हाडा नागरिक सेवा आणि गृहनिर्माण योजना");

	}

	public void addBlogDescriptionEn() {
		waitUtil.waitForElement(blogDescriptionEnglish);
		Reporter.log("Adding Blog Description in Marathi", true);
		blogDescriptionEnglish.sendKeys("MHADA provides housing schemes and online services for citizens.");

	}

	public void addBlogDescriptionMR() {
		waitUtil.waitForElement(blogDescriptionMarathi);
		Reporter.log("Adding Blog Description In Marathi ", true);
		blogDescriptionMarathi.sendKeys("म्हाडा नागरिकांसाठी गृहनिर्माण योजना आणि ऑनलाइन सेवा उपलब्ध करून देते.");

	}

	public void addBlogContentEn() {

		waitUtil.waitForElement(blogContentEnglish);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].innerHTML='MHADA provides housing schemes and online services for citizens.';",
				blogContentEnglish);

		Reporter.log("Adding Blog Content English", true);
	}

	public void addBlogContentMR() {

		waitUtil.waitForElement(blogContentMarathi);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript(
				"arguments[0].innerHTML='म्हाडा आपल्या ऑनलाइन पोर्टलद्वारे विविध गृहनिर्माण योजना आणि नागरिक-केंद्रित सेवा उपलब्ध करून देते.';",
				blogContentMarathi);

		Reporter.log("Adding Blog Content Marathi", true);
	}

	public void clickOnCalendar() {
		waitUtil.waitForElement(ClickCalendar);
		Reporter.log("Clicking On Calandar", true);
		ClickCalendar.click();

	}

	public void clickOnDate() {
		waitUtil.waitForElement(selectDate);
		Reporter.log("Selecting Date", true);
		selectDate.click();

	}

	public void uploadImage() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].style.display='block';", clickUploadImageIcon);

		clickUploadImageIcon.sendKeys("C:\\Users\\ANKUSH\\Downloads\\900 x 600.jpg");

		Reporter.log("Uploading Image For Blog", true);
	}

	public void clickOnSubmitButton() {

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", submitButton);

	    Reporter.log("Clicking On Submit Button", true);
	}

//	public void addingBlog(String blogTitleEn, String blogTitleMR, String blogDescriptionEn, String blogDescriptionMr,
//			String blogContentEn, String blogContentMr) {
//		profile.click();
//		profile.click();
//		addBlog.click();
//		Select select = new Select(selectCategoty);
//		select.selectByVisibleText("IT (Information & Technology)");
//		blogTitleEng.sendKeys(blogTitleEn);
//		blogTitleMarathi.sendKeys(blogTitleMR);
//		blogDescriptionEnglish.sendKeys(blogDescriptionEn);
//		blogDescriptionMarathi.sendKeys(blogDescriptionMr);
//		blogContentEnglish.sendKeys(blogContentEn);
////		blogContentMarathi.
//
//	}

}
