package dragAndDropSliders;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DragAndDropSlidersClass {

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
		System.out.println("DragAndDropSliders LT Session ID: " + driver.getSessionId().toString());
	}

	@Test(timeOut = 20000)
	public void TestScenario2() throws InterruptedException {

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
		WebElement DrageAndDroplink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@href, 'drag-drop-range-sliders-demo')]")));
		driver.executeScript("arguments[0].click();", DrageAndDroplink);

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

		WebElement slider3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='slider3']/div/input")));
		Actions move = new Actions(driver);
		Actions action = (Actions) move.dragAndDropBy(slider3, 99, 0);
		action.perform();

		WebElement Expected_Range = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='slider3']/div/output")));
		String Expe_range = Expected_Range.getText();
		String Actual_Range = "95";

		if (Expe_range.contains(Actual_Range)) {
			System.out.println("Range is matched");
		} else {
			System.out.println("Range is not matched!");
		}

	}

	@AfterMethod
	public void tearDown() {
		driver.executeScript("lambda-status=" + Status);
		driver.quit();
	}

}
