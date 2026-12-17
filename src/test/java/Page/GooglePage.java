package Page;

import org.openqa.selenium.WebDriver;

public class GooglePage {

	WebDriver driver;
	
	public GooglePage(WebDriver driver) {
		
		this.driver = driver;
		
	}
	
	public void openGoogle() {
		
		driver.get("https://www.google.com/");
		
	}
	public String getPageTitle() {
		return driver.getTitle();
	}
}
