package Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

//Devops Assignment
public class Devops {
	
	private WebDriver driver;
	private static final String GRID_URL = "http://localhost:4444/wd/hub"; // update if running inside Docker

	@Parameters({"browser"})
	@BeforeMethod
	public void setUp (@Optional("chrome") String browser) throws MalformedURLException, InterruptedException {
	DesiredCapabilities capabilities = new DesiredCapabilities();
	switch (browser.toLowerCase()) {
	case "chrome":
	capabilities.setBrowserName("chrome");
	Thread.sleep(5000);	
	break;
	case "firefox":
	capabilities.setBrowserName("firefox");
	Thread.sleep(5000);	
	break;
	case "edge":
	capabilities.setBrowserName("MicrosoftEdge");
	Thread.sleep(5000);	
	break;
	default:
	throw new IllegalArgumentException("Unsupported browser: " + browser);
	}
		driver = new RemoteWebDriver(new URL(GRID_URL), capabilities);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Test
	public void testSearchLaptop() {
	driver.get("https://www.amazon.in");
	String title = driver.getTitle();
    System.out.println("Page title: " + title);
	}
	@AfterMethod
	public void tearDown() {
	if (driver != null) {
	driver.quit();
	}
	}
	}
