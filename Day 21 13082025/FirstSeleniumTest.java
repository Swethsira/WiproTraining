import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import java.util.List;

public class FirstSeleniumTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("First Selenium Test");
		/*
		 * WebDriver driver = new ChromeDriver(); 
		 * driver.get("https://www.google.com");
		 * System.out.println("Title: " + driver.getTitle());
		 * 
		 * driver.quit(); // Close the browser
		 * 
		 */

		// Set path to your chromedriver.exe
		// System.setProperty("webdriver.chrome.driver",
		// "C:\\Users\\eshan\\Downloads\\chromedriver.exe");

		WebDriver driver=null; 
		try {
		// Launch Chrome browser
		driver = new ChromeDriver();

		// Go to Google
		driver.get("https://www.swiggy.com");

		// Find all elements with a 'name' attribute
        List<WebElement> elementsWithName = driver.findElements(By.xpath("//*[@name]"));

        // Print tag and name attribute for each
        for (WebElement element : elementsWithName) {
            String tagName = element.getTagName();
            String nameValue = element.getAttribute("name");
            System.out.println("Tag: " + tagName + ", name: " + nameValue);
        }

		// Print the title of the results page
		System.out.println("Search Results Page Title: " + driver.getTitle());

		// Close the browser
		driver.quit();
		}catch(Exception e) {}
	}}
	