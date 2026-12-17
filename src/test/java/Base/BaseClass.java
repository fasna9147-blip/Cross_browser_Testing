package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {

	
	    // WebDriver declaration
	    public WebDriver driver;

	    // Open browser
	    @BeforeMethod
	    @Parameters("browser")
	    public void openBrowser(String browser) {

	        if (browser.equalsIgnoreCase("chrome")) {
	        	
	        

	            driver = new ChromeDriver();

	        }
	        else if (browser.equalsIgnoreCase("edge")) {
	        	

	            driver = new FirefoxDriver();

	        }
	        else {

	            throw new IllegalArgumentException("Invalid browser: " + browser);

	        }
	             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
	    }

	    // Close browser
	    @AfterMethod
	    public void closeBrowser() {

	        if (driver != null) {

	            driver.quit();

	        }

	    }

	
	    }
