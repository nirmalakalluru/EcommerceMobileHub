
package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import pageObjects.HomePage;
import pageObjects.ProductPage;
import testBase.BaseClass;

public class ShopSelectingUnitedStates extends BaseClass {
	@Test
	public void ShopSelectingUnitedStatesTest() {
		HomePage hp = new HomePage(driver);
		// String homePage = hp.verifyHomePage();
		hp.clickCountryDropdown();
		hp.scrollToTextAndClick("United States");
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);
		String products = pp.getProductPageTitle();
		System.out.println(products);
		AssertJUnit.assertEquals(products, "Products");

	}
}