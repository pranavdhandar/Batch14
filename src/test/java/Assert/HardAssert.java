package Assert;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void main() throws InterruptedException {
	 String expected_url="driver.get(\"https://demowebshop.tricentis.com";
         WebDriver driver=new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
         driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("pranavdhandar02@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("pranav@123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(3000);
		String actual_url=driver.getCurrentUrl();
		assertEquals(actual_url, expected_url);
        System.out.println("I am in DWS ");
}

}