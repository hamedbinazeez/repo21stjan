package testNGfeatures;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import junit.framework.Assert;

@Listeners(ParalleTest.class)
public class listenersclass  {
	public WebDriver driver;
    @Test
    public void EdgeTestfailure() {	 
        //Initializing the firefox driver (Gecko)
    	System.setProperty("webdriver.edge.driver", "D:\\Selenium\\webdrivers\\edgedriver_win64\\msedgedriver.exe");	  
    	driver=new EdgeDriver();
    driver.get("https://www.google.com"); 
    String title=driver.getTitle();
	System.out.println(title);
	Assert.assertEquals("Google1",title); 
    driver.quit();
     }

    @Test
	public void ChromeTest()
	{ 
  //Initialize the chrome driver
    	System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\webdrivers\\chromedriver_win64\\chromedriver.exe");
		driver=new ChromeDriver();
  driver.get("https://www.google.com"); 
  String title=driver.getTitle();
	System.out.println(title);
	Assert.assertEquals("Google",title); 
  driver.quit();
	}
    
    @Test(priority=1)  // Skip Test
	public void SkipTest() {
		throw new SkipException("Skipping The Test Method ");
}
}