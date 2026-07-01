package testClasses;

import org.testng.annotations.Test;

import MHADA_POM.WebinarPOM;

public class WebinarTestClass extends LoginFlowTestClass {

	WebinarPOM webinarpom;

	@Test
	public void webinarTC() throws InterruptedException {
		webinarpom = new WebinarPOM(driver);
		Thread.sleep(4000);
		webinarpom.clickOnProfile();
		webinarpom.clickOnWebinar();
		webinarpom.scrollSlowlyTillEndOfPage();

	}
}
