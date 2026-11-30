
package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import pageObjects.HomePage;
import testBase.BaseClass;

public class LaunchApp extends BaseClass {
	@Test
	public void LaunchAppTest() {
		HomePage hp = new HomePage(driver);
		String homePage = hp.verifyHomePage();
		System.out.println(homePage);
		AssertJUnit.assertEquals(homePage, "Enter name here");

	}
}