package basic;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class basic {
	@Test
	public  void main() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("www.google.com");
	}

}
