package com.appium.Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.appium.TestUtils.BaseTest;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;




public class TC_01 extends BaseTest {

//instead of writing all the TC separately in diff classes,if we have any TC tests on the same page we can write in single class using before method to strt of each TC instead writing in diff classes.
	// for package and action use "adb shell dumpsys window | find "mCurrentFocus""
	// in cmd prompt after opening which page need to open in emulator

	@BeforeMethod
	public void preSetup() {
		Activity activity = new Activity("com.androidsample.generalstore",
				"com.androidsample.generalstore.MainActivity");
		((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent",
				"com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
	}

	@Test
	public void FillForm_ErrorMessage() throws InterruptedException {
		//driver.findElement(By.id("android:id/text1")).click();
		waitForElement(By.id("android:id/text1"), 5).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Belgium\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='Belgium']")).click();

		// driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Shiva");
		driver.hideKeyboard();

		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();

		// error msg when we not enter name and click login,we get error message
		String toastmsg = driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
		Assert.assertEquals(toastmsg, "Please enter your name");
		
	}

	@Test
	public void FillForm_PositiveFlow() throws InterruptedException {
		//driver.findElement(By.id("android:id/text1")).click();
		waitForElement(By.id("android:id/text1"), 5).click();

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Belgium\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='Belgium']")).click();

		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Shiva");
		driver.hideKeyboard();

		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();

		//Assert.assertTrue(driver.findElements(By.xpath("(//android.widget.Toast)[1]")).size() < 1);

	}

}
