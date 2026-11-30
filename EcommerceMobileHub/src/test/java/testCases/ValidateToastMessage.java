
package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import pageObjects.HomePage;
import testBase.BaseClass;

public class ValidateToastMessage extends BaseClass {
	@Test
	public void ValidateToastMessageTest() {
		HomePage hp = new HomePage(driver);
		hp.clickLetsShop();
		String msg = hp.getToastMsg();
		System.out.println(msg);
		AssertJUnit.assertEquals(msg, "Please enter your name");
	}

}