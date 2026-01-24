/*package stepDefinitions;

import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Login {
	WebDriver driver = null;
	@Given("^user is already on Login Page$")
	public void user_is_already_on_Login_Page() throws Throwable {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\webdrivers\\chromedriver_win64\\chromedriver.exe");
	    driver = new ChromeDriver();
	    ChromeOptions cho= new ChromeOptions();
	    cho.addArguments("--incogniti");
		//driver.get("https://www.freecrm.com/index.html");
		System.setProperty("webdriver.edge.driver", "D:\\Selenium\\webdrivers\\edgedriver_win64\\msedgedriver.exe");
		driver=new EdgeDriver();
		//driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();
       
		driver.get("https://www.crmpro.com/");
		
		//driver.findElement(By.xpath("//span[text()='Log In']")).click();
		
	}
	
	@Then("^user enters UserName as \"([^\"]*)\" and Password as \"([^\"]*)\"$")
	public void user_enters_UserName_as_and_Password_as(String usrname, String pwds) {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.name("username")).sendKeys(usrname);
		driver.findElement(By.name("password")).sendKeys(pwds);
		//throw new PendingException();
	}


	@When("^title of login page is Free CRM$")
	public void title_of_login_page_is_Free_CRM() throws Throwable {
		String title = driver.getTitle();
		System.out.println(title);
		
		String expectedTitle="CRMPRO - CRM software for customer relationship management, sales, and support.";
		
		 Assert.assertEquals(expectedTitle, title);
		 Thread.sleep(10000);
	}

	//Reg Exp:
//	 //1. \"([^\"]*)\"
//	 //2. \"(.*)\"
	
	
@Then("^user entering \"(.*)\" and \"(.*)\"$")	
//@Then("^user enters UserName as un and Password as pw$")
public void user_enters_UserName_as_un_and_Password_as_pw(String un , String pwd) throws Throwable {
    // Write code here that turns the phrase above into concrete actions
	driver.findElement(By.name("username")).sendKeys(un);
	driver.findElement(By.name("password")).sendKeys(pwd);
	
}

	
	@Then("^user entering UserName as \"(.*)\" and Password as \"(.*)\"$")
	public void user_enters_un_and_password(String username, String password) throws Throwable {
		
		driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
		
		//driver.switchTo().defaultContent();
	    // Write code here that turns the phrase above into concrete actions
		WebDriverWait wait=new WebDriverWait(driver, 80); 
        wait.until(ExpectedConditions.visibilityOfElementLocated((By) driver.findElement(By.name("email"))));
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
	    
	}
	@Then("^user enter details of new contacts \"([^\"]*)\" and \"([^\"]*)\"$")
	public void user_enter_details_of_new_contacts_and(String fname, String lname) throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
//		driver.findElement(By.xpath("//button[text()='Create']")).click();
		driver.findElement(By.xpath("//input[@name='first_name']")).sendKeys(fname);
		driver.findElement(By.xpath("//input[@name='surname']")).sendKeys(lname);
	}

@Then("^user clicks on new contact$")
public void user_clicks_on_new_contact() throws Throwable {
    // Write code here that turns the phrase above into concrete actions\
	driver.switchTo().frame("mainpanel");
	Actions action = new Actions(driver);
	action.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Contacts')]"))).build().perform();	
	driver.findElement(By.xpath("//a[contains(text(),'New Contact')]")).click();

  
}
	@Then("^user saves the contact$")
	public void user_saves_the_contact() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
		
		driver.findElement(By.xpath("//input[@value='Save and Create Another (same company)']//preceding-sibling::input[@value='Save']")).click();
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
	 @And("^user closes the browser$")
	 public void user_closes_the_browser() {
		 driver.quit();
	 }


}
*/