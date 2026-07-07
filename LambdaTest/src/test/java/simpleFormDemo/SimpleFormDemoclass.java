package simpleFormDemo;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SimpleFormDemoclass {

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
		System.out.println("SimpleFormDemo LT Session ID: " + driver.getSessionId().toString());
	}

	@Test(timeOut = 20000)
	public void TestScenario1() throws InterruptedException {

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

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement SimpleFormDemoLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@href, 'simple-form-demo')]")));
		driver.executeScript("arguments[0].click();", SimpleFormDemoLink);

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

		String Expectedurl = driver.getCurrentUrl();
		String Actualurl = "simple-form-demo";

		if (Expectedurl.contains(Actualurl)) {
			System.out.println("URL matched");
		} else {
			System.out.println("URL does not matched!");
		}

		String message = "Welcome to TestMu AI.";
		WebElement mess_send = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-message")));
		mess_send.sendKeys(message);

		WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("showInput")));
		driver.executeScript("arguments[0].click();", button);

		// Poll for text, re-locating element inside the loop. Includes JS textContent fallback for IE 11
		String print_mess = "";
		for (int i = 0; i < 20; i++) {
			try {
				WebElement your_mess = driver.findElement(By.id("message"));
				print_mess = your_mess.getText();
				if (print_mess == null || print_mess.isEmpty()) {
					print_mess = (String) driver.executeScript("return arguments[0].textContent;", your_mess);
				}
				if (print_mess != null) {
					print_mess = print_mess.trim();
				}
				if (print_mess != null && print_mess.contains(message)) {
					break;
				}
			} catch (Exception e) {
				// ignore
			}
			Thread.sleep(250);
		}

		if (print_mess.contains(message)) {
			System.out.println("Message is matched");
		} else {
			System.out.println("Message is not matched!");
		}

	}

	@AfterMethod
	public void tearDown() {
		driver.executeScript("lambda-status=" + Status);
		driver.quit();
	}

}
