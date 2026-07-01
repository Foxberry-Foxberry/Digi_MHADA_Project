package testClasses;

import org.testng.annotations.BeforeClass;

import MHADA_POM.CitizenLoginPOM;
import basePackage.BaseClass;

public class LoginFlowTestClass extends BaseClass {

	CitizenLoginPOM login;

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

	    // Dashboard/Profile load होण्यासाठी
	    Thread.sleep(5000);

	    System.out.println("Login Successful");
	}
}