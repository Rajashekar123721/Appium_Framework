package com.appium.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.appium.TestUtils.BaseTest;
import com.pageobjects.android.CartPage;
import com.pageobjects.android.FormPage;
import com.pageobjects.android.ProductCatalogue;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.functions.ExpectedCondition;

public class TC_04_HybridApp extends BaseTest {

	@Test(dataProvider = "getData",groups="Smoke")
	public void FillForm(HashMap<String, String> input) throws InterruptedException {

		formPage.setNameField(input.get("name"));
		formPage.setGender(input.get("gender"));
		formPage.setCountrySelection(input.get("country"));
		ProductCatalogue productCatalogue = formPage.submitButton(); // instead of creating objects here we can create in pages
		productCatalogue.addItemToCartByIndex(0);
		productCatalogue.addItemToCartByIndex(0);
		CartPage cartPage = productCatalogue.goToCartPage();// same here instead of creating objects here we are creating in pages

		double totalSum = cartPage.getProductsSum();
		double displayFormattedSum = cartPage.getTotalAmountDisplayed();
		Assert.assertEquals(totalSum, displayFormattedSum);
		cartPage.acceptTermsAndConditions();
		//cartPage.submitButton();

	}

	@BeforeMethod
	public void preSetup() {
		formPage.setActivity();
	}

	@DataProvider
	public Object[][] getData() throws IOException {
		// D:\Edureka Training\Eclipseprojects\AppiumFrameworkDesign\src\test\java\com\appium\testData\eCommerce.json
		// user.dir= D:\Edureka Training\Eclipse projects\AppiumFrameworkDesign
		List<HashMap<String,String>> data = getJsonData(System.getProperty("user.dir")+"//src//test//java//com//appium//testData//eCommerceUserDetails.json");
		// return new Object[][] { {"Shiva","female","Belgium"} , {
		// "Rajashekar","male","Belgium"}};
		return new Object[][] { {data.get(0)}, {data.get(1)}, {data.get(2)} };

	}

}
