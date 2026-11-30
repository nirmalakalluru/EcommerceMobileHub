package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductPage;

import testBase.BaseClass;

public class TermsAndConditions extends BaseClass {
	@Test
	public void TermsAndConditionsTest() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);

		// Scroll to Jordan Rings
		pp.scrollToText("Air Jordan 9 Retro");
		pp.clickAddToCart();
		pp.clickViewCart();

		CartPage cp = new CartPage(driver);
		cp.clickTCCheckBox();

		// Read terms and condition -longClickGesture
		cp.longClickTermsButton();

		String title = cp.getAlertTitle();
		System.out.println(title);
		AssertJUnit.assertEquals(title, "Terms Of Conditions");
	}

}