package sideNavigationTestClass;

import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.AddForumPOM;

public class AddingForumTestClass extends LoginFlowTestClass {

	AddForumPOM addForumPom;


	@Test
	public void addingForum() throws InterruptedException {
		addForumPom = new AddForumPOM(driver);
		Thread.sleep(4000);

		addForumPom.clickOnProfile();
		Thread.sleep(4000);
		addForumPom.selectMyForumOption();
		Thread.sleep(4000);
		addForumPom.clickingOnAddForum();

		addForumPom.clickingCategoryDropdown();
		addForumPom.selectingCategory();

		addForumPom.addForumQuestionEn();
		addForumPom.addForumQuestionMr();

		addForumPom.addForumContentEn();
		addForumPom.addForumContentMr();

		addForumPom.clickingOnCalendar();

		addForumPom.selectingDate();
		Thread.sleep(4000);

		addForumPom.uploadImageForForum();
		

		addForumPom.clickOnSubmitButton();

	}
}
