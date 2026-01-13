package kristalball;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
          
public class Kristalball {
	 WebDriver driver;
	    
	    String url = "https://smartpad-customer-feedback.vercel.app/";

	    @BeforeClass
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    // Test Case 1: Check URL is opening
	    @Test(priority = 1)
	    public void verifyURLIsOpening() {
	        driver.get(url);
	        String currentUrl = driver.getCurrentUrl();

	        Assert.assertEquals(currentUrl, url, "URL did not launch successfully");
	    }

	    // Test Case 2: Verify all UI elements are visible
	    @Test(priority = 2)
	    public void verifyUIElementsAreVisible() {

	        List<WebElement> inputFields = driver.findElements(By.tagName("input"));
	        List<WebElement> buttons = driver.findElements(By.tagName("button"));

	        Assert.assertTrue(inputFields.size() > 0, "Input fields are not visible");
	        Assert.assertTrue(buttons.size() > 0, "Buttons are not visible");
	    }

	    // Test Case 3: Verify UI is responding (page not blank)
	    @Test(priority = 3)
	    public void verifyPageIsNotBlank() {

	        WebElement body = driver.findElement(By.tagName("body"));
	        String pageText = body.getText();

	        Assert.assertFalse(pageText.isEmpty(), "Page is blank or UI not responding");
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
