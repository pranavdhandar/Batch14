package basic;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Exaple1 {

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("beforeSuite");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("beforeClass");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("beforeMethod");
	}
	@Test
	public void tes1() {
		System.out.println("test");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("beforeTest");
	}
	@AfterClass
	public void afterClass() {
		System.out.println("BeforeClass");
	}
	@AfterSuite
	public void afterSuite() {
		System.out.println("afterSuite");
	}
	@AfterTest
	public void afterTest() {
		System.out.println("afterTest");
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("afterMethod");
	}
}