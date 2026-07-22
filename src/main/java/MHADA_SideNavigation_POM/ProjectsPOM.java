package MHADA_SideNavigation_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utilities.WaitUtility;

public class ProjectsPOM {
	WebDriver driver;
	WaitUtility waitUtil;

	// Variable
	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='Projects']")
	private WebElement projects;

	@FindBy(xpath = "//button[normalize-space()='Upcoming Projects']")
	private WebElement upcomingProjectsTab;

	@FindBy(xpath = "//button[normalize-space()='Ongoing Projects']")
	private WebElement ongoingProjectsTab;

	// Constructor
	public ProjectsPOM(WebDriver driver) {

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
	
	public void clickOnProjects() {
		// Click On Projects From Side Navigation 
	    waitUtil.waitForElement(projects);
	    projects.click();

	    Reporter.log("Clicking On Projects", true);
	}
	// Click On Upcoming Projects Tab
	public void clickOnUpcomingProjectsTab() {

	    waitUtil.waitForElement(upcomingProjectsTab);
	    upcomingProjectsTab.click();

	    Reporter.log("Clicking On Upcoming Projects Tab", true);
	}
	// Click On Ongoing Projects Tab
	public void clickOnOngoingProjectsTab() {

	    waitUtil.waitForElement(ongoingProjectsTab);
	    ongoingProjectsTab.click();

	    Reporter.log("Clicking On Ongoing Projects Tab", true);
	}

}
