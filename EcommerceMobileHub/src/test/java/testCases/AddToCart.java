package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductPage;

import testBase.BaseClass;

public class AddToCart extends BaseClass {
	@Test
	public void AddToCartTest() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);

		// Scroll to Jordan Rings
		pp.scrollToText("Air Jordan 9 Retro");
		pp.clickAddToCart();
		pp.clickViewCart();

		CartPage cp = new CartPage(driver);
		String lastPageProduct = cp.getAddedproductName();
		System.out.println(lastPageProduct);
		AssertJUnit.assertEquals(lastPageProduct, "Air Jordan 9 Retro");
	}

}