package sideNavigationTestClass;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import MHADA_SideNavigation_POM.CitizenLoginPOM;
import MHADA_SideNavigation_POM.LogoutPOM;
import basePackage.BaseClass;

public class LoginFlowTestClass extends BaseClass {

	CitizenLoginPOM login;
	LogoutPOM logout;

	@BeforeClass
	public void loginApplication() throws InterruptedException {

		login = new CitizenLoginPOM(driver);

		Thread.sleep(2000);

		login.clickOnCitizenLoginButton();

		Thread.sleep(2000);

		login.enterMobileNumber("8888887788");

		Thread.sleep(2000);

		login.clickVerifyButton();

		// OTP fields load होण्यासाठी
		Thread.sleep(5000);

		login.enterOTP("9999");

		Thread.sleep(2000);

		login.verifyOTP();

		Thread.sleep(5000);

		System.out.println("Login Successful");
	}

	@AfterClass
	public void logoutApplication() throws InterruptedException {

		logout = new LogoutPOM(driver);

		Thread.sleep(2000);

		logout.clickOnProfile();

		Thread.sleep(2000);

		logout.clickOnLogout();

		Thread.sleep(2500);

		System.out.println("Logout Successful");
	}

}