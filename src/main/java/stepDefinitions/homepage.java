/*package stepDefinitions;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import cucumber.api.DataTable;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class homepage {
	WebDriver driver;
	@Given("^user is already on Login Page$")
	public void user_is_already_on_Login_Page() throws Throwable {
		//System.setProperty("webdriver.edge.driver", "D:\\Selenium\\webdrivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//System.setProperty("webdriver.edge.driver", "D:\\Selenium\\webdrivers\\edgedriver_win64\\msedgedriver.exe");
	    //driver = new EdgeDriver();
	    //ChromeOptions cho= new ChromeOptions();
	    //cho.addArguments("--incogniti");
		//driver.get("https://www.freecrm.com/index.html");
		System.setProperty("webdriver.edge.driver", "D:\\Selenium\\webdrivers\\edgedriver_win64\\msedgedriver.exe");
		driver=new EdgeDriver();
		//driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();
       
		driver.get("https://www.crmpro.com/");
		
		//driver.findElement(By.xpath("//span[text()='Log In']")).click();
		
	}
	@When("^title of login page is Free CRM$")
	public void title_of_login_page_is_Free_CRM() throws Throwable {
		String title = driver.getTitle();
		System.out.println(title);
		
		String expectedTitle="CRMPRO - CRM software for customer relationship management, sales, and support.";
		
		 Assert.assertEquals(expectedTitle, title);
		 Thread.sleep(12000);
	}
	@Then("^user enters credentials$")
		public void user_enters_credentials(DataTable dt) {
			List<List<String>> contactdata=dt.raw();
			driver.findElement(By.name("username")).sendKeys(contactdata.get(0).get(0));
			driver.findElement(By.name("password")).sendKeys(contactdata.get(0).get(1));
			
		}
	
	@Then("^user clicks on login button$")
	public void user_clicks_on_login_button() throws Throwable {
		//driver.findElement(By.xpath("//input[@type='submit']")).click();
		WebElement element = driver.findElement(By.xpath("//input[@type='submit']"));
		JavascriptExecutor executor = (JavascriptExecutor)driver;
		executor.executeScript("arguments[0].click();", element);
	   // driver.findElement(By.xpath("//div[@class='ui fluid large blue submit button']")).click();
	   
	}	
	@Then("^user is on home page$")
	 public void user_is_on_hopme_page() throws InterruptedException{
	 String title = driver.getTitle();
	 System.out.println("Home Page title ::"+ title);
	 Assert.assertEquals("CRMPRO", title);
	 Thread.sleep(4000);
	 }
	 @Then("^user clicks on new contact$")
	 public void user_clicks_on_new_contact() throws Throwable {
	     // Write code here that turns the phrase above into concrete actions\
	 	driver.switchTo().frame("mainpanel");
	 	Actions action = new Actions(driver);
	 	action.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Contacts')]"))).build().perform();	
	 	driver.findElement(By.xpath("//a[contains(text(),'New Contact')]")).click();

	   
	 }
	 
	 @Then("^user enter details of new contacts")
		public void user_enter_details_of_new_contacts(DataTable dt) {
		    // Write code here that turns the phrase above into concrete actions
//			driver.findElement(By.xpath("//button[text()='Create']")).click();
		 List<List<String>> dealData=dt.raw();
			driver.findElement(By.xpath("//input[@name='first_name']")).sendKeys(dealData.get(0).get(0));
			driver.findElement(By.xpath("//input[@name='surname']")).sendKeys(dealData.get(0).get(1));
		}
	 
	 @Then("^user saves the contact$")
		public void user_saves_the_contact() throws Throwable {
		    // Write code here that turns the phrase above into concrete actions
			
			driver.findElement(By.xpath("//input[@value='Save and Create Another (same company)']//preceding-sibling::input[@value='Save']")).click();
		}
	 @And("^user closes the browser$")
	 public void user_closes_the_browser() {
		 driver.quit();
	 }

	

}
*/