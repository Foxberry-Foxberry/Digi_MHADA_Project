package sideNavigationTestClass;
import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.BlogAddToFavPOM;

public class BlogAddToFavTestClass extends LoginFlowTestClass {

	BlogAddToFavPOM addBlogToFav;

	// Number of Blogs to Add in Favorite
	int totalBlogs = 4;

	@Test
	public void addBlogFav_TC() throws InterruptedException {

		addBlogToFav = new BlogAddToFavPOM(driver);

		addBlogToFav.clickOnFeeds();

		addBlogToFav.deselectSelectAll();

		addBlogToFav.selectBlogCheckbox();

		addBlogToFav.waitForFeedPageToLoad();

		int availableBlogs = addBlogToFav.getFeedCount();

		System.out.println("Total Blogs Available : " + availableBlogs);

		int blogsToAdd = Math.min(availableBlogs, totalBlogs);

		// Add Blogs To Favourite
		for (int i = 1; i <= blogsToAdd; i++) {

			addBlogToFav.openFeedCard(i);

			addBlogToFav.clickOnAddToFavorite();

			addBlogToFav.waitForToast();

			driver.navigate().back();

			addBlogToFav.waitForFeedPageToLoad();

			Thread.sleep(2000);
		}
		// Navigate To Favourite Page
		addBlogToFav.clickOnProfile();

		addBlogToFav.clickFavourite();
		Thread.sleep(4000);

		int favouriteCount = addBlogToFav.getFavouriteBlogCount();

		System.out.println("Favourite Blog Count : " + favouriteCount);

		int blogsToRemove = Math.min(favouriteCount, blogsToAdd);

		// Remove Blogs From Favourite
		addBlogToFav.removeFavouriteBlogs(blogsToRemove);

		System.out.println("Favourite Blogs Removed Successfully");
	}
}