package inputFormSubmit;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class InputFormSubmitClass {

	private RemoteWebDriver driver;
	private String Status = "passed";

	@BeforeMethod
	@Parameters({"browser", "version", "platform"})
	public void setup(String browser, String version, String platform, Method m, ITestContext ctx) throws MalformedURLException {
		String username = System.getenv("LT_USERNAME") == null ? "NitishKVerma" : System.getenv("LT_USERNAME");
		String authkey = System.getenv("LT_ACCESS_KEY") == null ? "LT_3lMiEiSXPaBiOHKDqRPB1dAgzI04po9STptu6mzu4JYFL5S"
				: System.getenv("LT_ACCESS_KEY");
		String hub = "@hub.lambdatest.com/wd/hub";

		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("platform", platform);
		caps.setCapability("browserName", browser);
		caps.setCapability("version", version);
		caps.setCapability("resolution", "1024x768");
		caps.setCapability("build", "Selenium Java 101 Certification");
		caps.setCapability("name", m.getName() + " - " + this.getClass().getSimpleName());
		caps.setCapability("plugin", "git-testng");

		// Enable network, video, visual, and console logs
		caps.setCapability("network", true);
		caps.setCapability("video", true);
		caps.setCapability("visual", true);
		caps.setCapability("console", true);

		driver = new RemoteWebDriver(new URL("https://" + username + ":" + authkey + hub), caps);
		System.out.println("InputFormSubmit LT Session ID: " + driver.getSessionId().toString());
	}

	@Test(timeOut = 20000)
	public void TestScenario3() throws InterruptedException {

		driver.get("https://www.testmuai.com/selenium-playground/");
		driver.manage().window().maximize();

		// Inject CSS to globally hide Cookiebot consent overlays and prevent click blocking
		try {
			driver.executeScript(
				"var style = document.createElement('style');" +
				"style.type = 'text/css';" +
				"style.innerHTML = '*[id*=\"Cookiebot\"], *[class*=\"Cookiebot\"], #CybotCookiebotDialogBodyUnderlay { display: none !important; pointer-events: none !important; }';" +
				"document.head.appendChild(style);"
			);
		} catch (Exception e) {
			// ignore
		}

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement InputFormLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@href, 'input-form-demo')]")));
		driver.executeScript("arguments[0].click();", InputFormLink);

		// Inject CSS style rule on the new page as well
		try {
			driver.executeScript(
				"var style = document.createElement('style');" +
				"style.type = 'text/css';" +
				"style.innerHTML = '*[id*=\"Cookiebot\"], *[class*=\"Cookiebot\"], #CybotCookiebotDialogBodyUnderlay { display: none !important; pointer-events: none !important; }';" +
				"document.head.appendChild(style);"
			);
		} catch (Exception e) {
			// ignore
		}



		WebElement name = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("name")));
		WebElement submit = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='Submit']")));
		driver.executeScript("arguments[0].click();", submit);

		String Expected_validation = name.getAttribute("validationMessage");
		
		// Assert that the validation message is shown correctly.
		// Note: Browsers may use "Please fill out this field.", "Please fill in this field.", or "This is a required field" (IE)
		Assert.assertTrue(
			Expected_validation.equals("Please fill out this field.") || 
			Expected_validation.equals("Please fill in this field.") ||
			Expected_validation.equals("This is a required field"),
			"Validation message is not as expected: " + Expected_validation
		);

		if (Expected_validation.contains("Please fill") || Expected_validation.contains("required")) {
			System.out.println("Validation is properly appear.");
		} else {
			System.out.println("Validation is not properly appear.");
		}

		name.sendKeys("TestName");

		WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputEmail4")));
		email.sendKeys("Test123@gmail.com");

		WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputPassword4")));
		password.sendKeys("Test@1234");

		WebElement company = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("company")));
		company.sendKeys("TestCompany");

		WebElement website = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("websitename")));
		website.sendKeys("Testdomain.com");

		WebElement country = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("country")));
		
		// Use JavaScript to select country value "US" to prevent overlay click block failures
		driver.executeScript(
			"arguments[0].value = 'US';" +
			"var event = document.createEvent('HTMLEvents');" +
			"event.initEvent('change', true, true);" +
			"arguments[0].dispatchEvent(event);", 
			country
		);

		WebElement city = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputCity")));
		city.sendKeys("TestCity");

		WebElement address1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputAddress1")));
		address1.sendKeys("TestAddress1");

		WebElement address2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputAddress2")));
		address2.sendKeys("TestAddress2");

		WebElement state = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputState")));
		state.sendKeys("TestState");

		WebElement zipcode = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputZip")));
		zipcode.sendKeys("360002");

		driver.executeScript("arguments[0].click();", submit);

		// Poll for text, re-locating element inside the loop. Includes JS textContent fallback for IE 11
		String Actualmessage = "";
		for (int i = 0; i < 20; i++) {
			try {
				WebElement successmessage = driver.findElement(By.className("success-msg"));
				Actualmessage = successmessage.getText();
				if (Actualmessage == null || Actualmessage.isEmpty()) {
					Actualmessage = (String) driver.executeScript("return arguments[0].textContent;", successmessage);
				}
				if (Actualmessage != null) {
					Actualmessage = Actualmessage.trim();
				}
				if (Actualmessage != null && !Actualmessage.isEmpty()) {
					break;
				}
			} catch (Exception e) {
				// ignore StaleElementReferenceException and retry
			}
			Thread.sleep(250);
		}

		String Expectedmessage = "Thanks for contacting us, we will get back to you shortly.";

		Assert.assertEquals(Actualmessage, Expectedmessage);

		if (Actualmessage.equals(Expectedmessage)) {
			System.out.println("Success message is properly appear.");
		} else {
			System.out.println("Success message is not properly appear.");
		}

	}

	@AfterMethod
	public void tearDown() {
		driver.executeScript("lambda-status=" + Status);
		driver.quit();
	}
}
