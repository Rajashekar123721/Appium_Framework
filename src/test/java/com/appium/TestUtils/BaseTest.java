package com.appium.TestUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.ImmutableMap;
import com.pageobjects.android.FormPage;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest {

	public AppiumDriverLocalService service;
	public AndroidDriver driver;
	public FormPage formPage;

	@BeforeClass(alwaysRun=true)
	public void ConfigureAppium() throws URISyntaxException, IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//com//appium//resources//data.properties");
		prop.load(fis);
		String ipAddress = prop.getProperty("ipAddress");
		String portInStringFormat = prop.getProperty("port"); // here port value is in string format in order to change it into int we use parse int
		int port = Integer.parseInt(portInStringFormat);

		service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\graja\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress(ipAddress).usingPort(port).build();

		service.start();

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(prop.getProperty("AndroidDeviceName")); // get it from prop file
		options.setChromedriverExecutable("C:\\Users\\graja\\Downloads\\136.0.7103.49 chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		options.setApp(System.getProperty("user.dir") + "//src//test//java//resources//General-Store.apk");

		 driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);

		//driver = new AndroidDriver(service.getUrl(), options);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));
		formPage = new FormPage(driver);
	}
	
	public WebElement waitForElement(By locator, int timeoutInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}


	public Double getFormattedAmount(String amount) {
		Double price = Double.parseDouble(amount.substring(1));
		return price;

	}

	public void longPressAction(WebElement element) {
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(), "duration", 2000));
	}

	// to read the eCommerce json file
	public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {

		// convert json file content to json string
		String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);

		// jsonstring to hashmap
		ObjectMapper mapper = new ObjectMapper();
		// create data sets into hashmaps separately listed
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,new TypeReference<List<HashMap<String, String>>>() {});
		return data;
	}
	
	public String getScreenshotPath(String testCaseName,AndroidDriver driver) throws IOException {
		File source=driver.getScreenshotAs(OutputType.FILE);
		String destinationFile=System.getProperty("user.dir")+"\\results"+testCaseName+".png";
		FileUtils.copyFile(source, new File(destinationFile));
		return destinationFile;
		//1.capture and place in folder
		//2.extent report pick file and attach to report
	}

	@AfterClass(alwaysRun=true)
	public void teardown() {
		driver.quit();
		service.stop();
	}

}
