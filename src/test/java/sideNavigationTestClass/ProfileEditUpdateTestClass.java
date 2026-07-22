package sideNavigationTestClass;

import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.ProfileEditUpdatePOM;

public class ProfileEditUpdateTestClass extends LoginFlowTestClass {

	ProfileEditUpdatePOM profileEditUpdate;

	@Test
	public void profileEditUpdateTC() throws InterruptedException {
		profileEditUpdate = new ProfileEditUpdatePOM(driver);
		Thread.sleep(5000);

		profileEditUpdate.clickOnProfile();
		Thread.sleep(4000);
		profileEditUpdate.selectProfileOptionFromNavigation();
		Thread.sleep(3000);
		profileEditUpdate.clickingOnEditProfile();
		Thread.sleep(3000);
		profileEditUpdate.updateFullName("Ankush Fox");
		profileEditUpdate.updatingEmail("ankush01@gmail.com");
		profileEditUpdate.clickingOnBoardDropdown();
		profileEditUpdate.selectBoardOption();
		profileEditUpdate.clickingOnUpdatingProfile();
		profileEditUpdate.clickEmailToggle();
		profileEditUpdate.clickSMSToggle();
		profileEditUpdate.clickPushNotificationToggle();
		profileEditUpdate.verifyAllPreferencesClickable();

	}
}
