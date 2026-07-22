package sideNavigationTestClass;

import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.DigitalIDPOM;

public class DigitalIDTestClass extends LoginFlowTestClass {

	DigitalIDPOM digitalid;

	@Test
	public void digitalIDTC() throws InterruptedException {
		digitalid = new DigitalIDPOM(driver);
		Thread.sleep(3000);
		digitalid.clickOnProfile();
		Thread.sleep(3000);
		digitalid.clickingOnDigitalIDFromNavigation();
		digitalid.clickingOnidCard();
		Thread.sleep(3000);
		digitalid.clickinOnQRCode();
		Thread.sleep(3000);

	}
}
