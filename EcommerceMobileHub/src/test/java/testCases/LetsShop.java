
package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import pageObjects.HomePage;
import pageObjects.ProductPage;

import testBase.BaseClass;

public class LetsShop extends BaseClass {
	@Test
	public void LetsShopTest() {
		HomePage hp = new HomePage(driver);
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);
		String products = pp.getProductPageTitle();
		System.out.println(products);
		AssertJUnit.assertEquals(products, "Products");
	}

}