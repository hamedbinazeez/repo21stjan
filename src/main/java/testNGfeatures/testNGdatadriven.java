package testNGfeatures;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testNGdatadriven {
WebDriver driver;

		
		@BeforeMethod
		public void setUP() {
			System.out.println("setup");
			
		}
		@BeforeSuite
		public void bsuite() {
			System.out.println("before suite");
		}
		@BeforeTest
		public void btest() {
			System.out.println("before test");
		}
		@BeforeClass
		public void bclass() {
			System.err.println("before class");
		}
		@BeforeMethod
		public void bmethod() {
			System.out.println("before method");
		}
		@Test
		public void test() {
			System.out.println("Test");
			}
		
		@AfterMethod
		public void amethod() {
			System.out.println("after method");
			
		}
		@AfterClass
		public void aclass() {
			System.out.println("after class");
		}
		@AfterTest
		public void atest() {
			System.out.println("after test");
		}
		
		@AfterSuite
		public void asuite() {
			System.out.println("after suite");
		}
	

}
