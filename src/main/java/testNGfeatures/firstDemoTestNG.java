package testNGfeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import junit.framework.Assert;

public class firstDemoTestNG implements ITestListener  {
	
	SoftAssert softassert = new SoftAssert();
	WebDriver driver;
	@BeforeMethod
    @Parameters({"browser"})
	
	public void SetUp(@Optional("edge")String broser) {
	//if (broser.equalsIgnoreCase("EDGE")) 
		{
		System.out.println("Browser from the parameters is "+broser);
	//System.setProperty("webdriver.edge.driver", "D:\\Selenium\\webdrivers\\edgedriver_win64\\msedgedriver.exe");	
	//driver=new EdgeDriver();
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\webdrivers\\chromedriver_win64\\chromedriver.exe");
		driver=new ChromeDriver();
		  driver.get("https://www.google.com/"); 
		  Reporter.log("browser opened");
	 	}
}
	@Test(priority=1,groups="Titletest",enabled=true)
	
	public void Titletest() {
		String title=driver.getTitle();
		System.out.println(title);
		Assert.assertEquals("Google123",title, "title not matched"); 
		
		Reporter.log("title test done");
		softassert.assertAll();
		Reporter.log("title validated");
	}
	@Test(priority=2,groups="logo Test",dependsOnMethods= {"Titletest"}, enabled=true,timeOut=500)
	@Parameters({"val1","val2","myname"})
	public void logotest(@Optional("1")int a, @Optional("2") int b,@Optional("hamed") String name) {
		int d;
		//boolean c=driver.findElement(By.xpath("//img[contains(@id,'hplogo')]")).isDisplayed();
		System.out.println(d = a+b);
		System.out.println("my name is "+ name);
		softassert.assertAll();
		
		}
	@Test(priority=3,groups="links Availability Test")
	public void maillinktest() {
		boolean b = driver.findElement(By.xpath("//a[contains(text(),'Gmail')]")).isDisplayed(); 
		System.out.println(b);
		softassert.assertAll();
		Reporter.log("linked validated");
		}
	
	/*@Test(priority=3,groups="infiniteloop",timeOut = 3000)
	public void loopteset() throws InterruptedException {
		int i=1;
	while(i==1) {
		System.out.println(i);
	}
		
	}*/
	@AfterMethod
	public void amethod() {
		driver.quit();
		
	}
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("started test case is "+result.getName());
		
	}
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		
	}
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("failed test case is "+result.getName());
		
	}
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("skipped test case is "+result.getName());
		
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	
}
