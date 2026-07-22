package sideNavigationTestClass;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.AddBlogPOM;

public class AddingBlogTestClass extends LoginFlowTestClass {

	AddBlogPOM addingBlog;

	@BeforeMethod
	public void loginin() throws InterruptedException {

		LoginFlowTestClass log = new LoginFlowTestClass();
		Thread.sleep(7000);
	}

	@Test
	public void addingBlog() throws InterruptedException { 

		addingBlog = new AddBlogPOM(driver);

		Thread.sleep(5000);
		addingBlog.clickOnProfile();
		Thread.sleep(7000);
		addingBlog.selectMyBlogOption();
		Thread.sleep(5000);
		addingBlog.createNewBlog();
		Thread.sleep(3000);
		addingBlog.selectCategoryDropdown();
		Thread.sleep(2000);
		addingBlog.selectingCategory();
		Thread.sleep(2000);
		addingBlog.addBlogTitleEn();
		addingBlog.addBlogTitleMR();
		Thread.sleep(2000);
		addingBlog.addBlogDescriptionEn();
		addingBlog.addBlogDescriptionMR();
		Thread.sleep(4000);
		addingBlog.addBlogContentEn();
		Thread.sleep(4000);
		addingBlog.addBlogContentMR();
		Thread.sleep(4000);
		addingBlog.clickOnCalendar();
		Thread.sleep(4000);
		addingBlog.clickOnDate();
		Thread.sleep(4000);
		addingBlog.uploadImage();
		Thread.sleep(3000);
		addingBlog.clickOnSubmitButton();

		System.out.println("Blog Added Successfully");
	}
}