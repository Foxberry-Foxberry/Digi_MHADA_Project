package sideNavigationTestClass;

import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.MOM_POM;

public class MOMTestClass extends LoginFlowTestClass {
	MOM_POM momPom;

	@Test
	public void MOM_TC() throws InterruptedException {
		momPom = new MOM_POM(driver);
		Thread.sleep(4000);
		momPom.clickOnProfile();
		momPom.clickOnMOM();
		Thread.sleep(4000);

	}
}
