package mhadaServicesTestClass;
import org.testng.annotations.Test;

import MHADA_Services_POM.HousingLotteryPOM;
import sideNavigationTestClass.LoginFlowTestClass;

public class HousingLotteryTestClass extends LoginFlowTestClass {

	HousingLotteryPOM housingLotterypom;

	@Test
	public void hosuingLotteryTC() throws InterruptedException {
		housingLotterypom = new HousingLotteryPOM(driver);
		Thread.sleep(4000);
		housingLotterypom.clickOnMhadaService();
		Thread.sleep(8000);
		housingLotterypom.clickOnHousingLotteryService();
		Thread.sleep(5000);
		housingLotterypom.clickOnCheckHousingLotteryStatus();
		Thread.sleep(3000);
		housingLotterypom.enterHousingNumber("2240000003");
		Thread.sleep(3000);
		housingLotterypom.checkStatus();
		Thread.sleep(4000);

	}
}
