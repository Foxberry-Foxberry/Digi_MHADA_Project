package mhadaServicesTestClass;

import org.testng.annotations.Test;
import MHADA_Services_POM.RightToServicePOM;
import sideNavigationTestClass.LoginFlowTestClass;

public class RTSServiceTestClass extends LoginFlowTestClass {

	RightToServicePOM rtsPOM;

	@Test
	public void rtsServiceTC() throws InterruptedException {
		rtsPOM = new RightToServicePOM(driver);
		Thread.sleep(2000);
		rtsPOM.clickOnMHADAService();
		Thread.sleep(4000);
		rtsPOM.clickingOnRTSService();
		Thread.sleep(2000);
		rtsPOM.clickingOnrtsService();
		Thread.sleep(4000);
		rtsPOM.scrollToBottomSlowly();
		Thread.sleep(2000);
		rtsPOM.navigateBack();
		Thread.sleep(2000);

	}
}
