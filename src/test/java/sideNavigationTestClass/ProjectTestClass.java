package sideNavigationTestClass;

import org.testng.annotations.Test;

import MHADA_SideNavigation_POM.ProjectsPOM;

public class ProjectTestClass extends LoginFlowTestClass {

	ProjectsPOM project;

	@Test
	public void projectTC() throws InterruptedException {
		project = new ProjectsPOM(driver);
		Thread.sleep(4000);

		project.clickOnProfile();
		Thread.sleep(4000);
		project.clickOnProjects();
		Thread.sleep(4000);
		project.clickOnUpcomingProjectsTab();
		Thread.sleep(4000);
		project.clickOnOngoingProjectsTab();
		Thread.sleep(4000);

	}
}
