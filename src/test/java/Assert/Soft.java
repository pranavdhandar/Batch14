package Assert;



	

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

	public class Soft {
		public static WebDriver driver=null;
		@Test
		public void main() throws InterruptedException
		{
			SoftAssert soft=new SoftAssert();
			soft.assertNull(driver,"it doesn't contain null");
			System.out.println("it contains null");
			String exceptedUrl="https://demowebshop.tricentis.com";
			  driver=new ChromeDriver();
			 soft. assertNotNull(driver,"contains null");
			  System.out.println("contains null");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(14));
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(1000);
			String actualurl=driver.getCurrentUrl();
			//soft.assertEquals(exceptedUrl,actualurl);
			soft.assertNotEquals(exceptedUrl,actualurl);
			System.out.println("i am dws");
			WebElement excellent=driver.findElement(By.id("pollansers-1"));
			excellent.click();
			//soft.assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
			soft.assertFalse(excellent.isSelected(),"Excellent radio button is  selected");
			System.out.println("Excellent radio button is not selected");
		}


		

	}