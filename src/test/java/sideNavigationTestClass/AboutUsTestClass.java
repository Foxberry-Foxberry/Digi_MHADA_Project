package sideNavigationTestClass;

import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.AboutUsPOM;

public class AboutUsTestClass extends LoginFlowTestClass {

	AboutUsPOM aboutUsPom;

	@Test
	public void aboutUsTc() throws InterruptedException {

		aboutUsPom = new AboutUsPOM(driver);
		Thread.sleep(3000);
		aboutUsPom.clickOnProfile();
		Thread.sleep(3000);
		aboutUsPom.ClickOnAboutUs();
		Thread.sleep(3000);
		aboutUsPom.ClickOnAboutMHADA();
		Thread.sleep(3000);

	}
}
