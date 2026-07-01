package testClasses;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import MHADA_POM.GroupsPOM;

public class GroupTestClass extends LoginFlowTestClass {

    GroupsPOM groupPom;

    @BeforeMethod
    public void initializeObjects() {

        groupPom = new GroupsPOM(driver);
    }

    @Test
    public void groupsTC() throws InterruptedException {

        // Login नंतर page load
        Thread.sleep(5000);

        groupPom.clickOnProfile();

        groupPom.clickOnGroups();

        groupPom.clickTestingGroup();

        groupPom.acceptgroup();

        groupPom.openGroup();

        groupPom.clickOnGroupInfo();

        groupPom.exitGroup();
    }
}