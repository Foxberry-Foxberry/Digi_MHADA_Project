package MHADA_SideNavigation_POM;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import utilities.WaitUtility;

public class BlogAddToFavPOM {

	WebDriver driver;
	WaitUtility waitUtil;

	// Feeds Tab
	@FindBy(xpath = "//a[@routerlink='/cep/feeds']")
	private WebElement feedsTab;

	// Feed Cards Count
	@FindBy(xpath = "//app-card-feeds[contains(@class,'modern-feed-card')]")
	private List<WebElement> feedCards;

	// Add To Favorite
	@FindBy(xpath = "//i[contains(@class,'favorite-icon')]")
	private WebElement addToFavoriteBtn;

	@FindBy(xpath = "//div[@class='profile ng-star-inserted']")
	private WebElement profile;

	@FindBy(xpath = "//span[normalize-space()='Favourite']")
	private WebElement favouriteOption;

	// Favourite Blog Containers
	@FindBy(xpath = "//app-card-feeds[contains(@class,'modern-feed-card')]")
	private List<WebElement> favouriteBlogs;

	// Constructor
	public BlogAddToFavPOM(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		waitUtil = new WaitUtility(driver);
	}

	// Click On Feeds
	public void clickOnFeeds() {

		waitUtil.waitForElement(feedsTab);
		feedsTab.click();

		Reporter.log("Clicking On Feeds Tab", true);
	}

	// Deselect Select All Checkbox
	public void deselectSelectAll() {

		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox' and @value='All']"));

		System.out.println("Checkbox Count = " + checkboxes.size());

		if (checkboxes.size() > 0) {

			checkboxes.get(0).click();

			Reporter.log("Deselecting Select All Checkbox", true);
		}
	}

	// Select Blog Checkbox
	public void selectBlogCheckbox() {

		By blogCheckboxLocator = By.xpath("//input[@type='checkbox' and @value='Blogs']");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(blogCheckboxLocator));

		if (!checkbox.isSelected()) {

			checkbox.click();

			Reporter.log("Selecting Blog Checkbox", true);
		}
	}

	// Open Blog Card
	public void openFeedCard(int index) {

	    By blogCardLocator =
	            By.xpath("(//app-card-feeds[contains(@class,'modern-feed-card')])[" + index + "]");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement blogCard =
	            wait.until(ExpectedConditions.elementToBeClickable(blogCardLocator));

	    blogCard.click();

	    Reporter.log("Opening Blog Card : " + index, true);
	}

	// Add To Favorite
	public void clickOnAddToFavorite() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement favoriteButton = wait.until(ExpectedConditions.elementToBeClickable(addToFavoriteBtn));

		favoriteButton.click();

		Reporter.log("Clicking On Add To Favorite", true);
	}

	public void waitForToastToDisappear() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@role='alert']")));

		Reporter.log("Toast Message Disappeared", true);
	}

	// Get Total Blog Count
	public int getFeedCount() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//app-card-feeds[contains(@class,'modern-feed-card')]")));

	    return feedCards.size();
	}

	// Wait For Feed Page Load
	public void waitForFeedPageToLoad() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//app-card-feeds[contains(@class,'modern-feed-card')]")));

	    Reporter.log("Feed Page Loaded Successfully", true);
	}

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

	public void clickFavourite() {
		waitUtil.waitForElement(favouriteOption);
		favouriteOption.click();
		Reporter.log("Clicking On Favourite  From Side Navigation", true);

	}

	public int getFavouriteBlogCount() {

		int count = favouriteBlogs.size();

		Reporter.log("Total Favourite Blogs : " + count, true);

		return count;
	}

	public void openFavouriteBlog(int index) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement blog = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//app-card-feeds[contains(@class,'modern-feed-card')])[" + index + "]")));

	    blog.click();

	    Reporter.log("Opening Favourite Blog : " + index, true);
	}

	public void removeFavouriteBlogs(int count) {

	    for (int i = 1; i <= count; i++) {

	        openFavouriteBlog(1);

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        WebElement favouriteBtn =
	                wait.until(ExpectedConditions.elementToBeClickable(addToFavoriteBtn));

	        favouriteBtn.click();

	        Reporter.log("Removing Favourite Blog : " + i, true);

	        waitForToast();

	        driver.navigate().back();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//app-card-feeds[contains(@class,'modern-feed-card')]")));
	    }
	}
	public void waitForToast() {

	    try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	}

}