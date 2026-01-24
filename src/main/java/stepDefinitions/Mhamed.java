/*  package stepDefinitions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import cucumber.api.java.After;
import cucumber.api.java.Before;

public class Mhamed {
	
	WebDriver driver ; 
	
	@Before
    public void beforeScenario(){
		  driver = new ChromeDriver();
		  System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\webdrivers\\chromedriver_win32\\chromedriver.exe");
		System.setProperty("webdriver.edge.driver", "D:\\Selenium\\webdrivers\\edgedriver_win64\\msedgedriver.exe");
  		driver=new EdgeDriver();
  		  driver = new ChromeDriver();
  		
  		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
  		driver.manage().window().maximize();
          System.out.println("This will run before the Scenario");
          System.out.println("******************************START**************************************************");
      }	
  	
  	@After
      public void afterScenario(){
  		driver.quit();
          System.out.println("This will run after the Scenario");
          
          System.out.println("*************************END***********************************************");
      }
  
  }

*/