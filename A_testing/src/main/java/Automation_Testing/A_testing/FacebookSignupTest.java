package Automation_Testing.A_testing;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

	public class FacebookSignupTest {

	    ChromeDriver driver;

	    // Launch browser and open Facebook
	    void launchBrowser() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.facebook.com/");
	    }
	    
//	    void selectInvalidDOB() {
//
//	        Select day = new Select(driver.findElement(By.id("day")));
//	        day.selectByVisibleText("10");
//
//	        Select month = new Select(driver.findElement(By.id("month")));
//	        month.selectByVisibleText("Jan");
//
//	        Select year = new Select(driver.findElement(By.id("year")));
//	        year.selectByVisibleText("2027"); 
//	    }

	    
	    void openCreateAccount() throws Exception {
	        driver.findElement(By.linkText("Create new account")).click();
	        Thread.sleep(3000);
	    }

	    
	    void enterInvalidData() {

	        // First name blank
	        driver.findElement(By.name("lastname")).sendKeys("gonate");

	        // Invalid mobile number
	        driver.findElement(By.name("reg_email__")).sendKeys("12345");

	        // Weak password
	        driver.findElement(By.name("reg_passwd__")).sendKeys("123");

	        // Select gender (Male)
	        driver.findElement(By.xpath("//input[@value='2']")).click();
	    }

	    void clickSignUp() {
	        driver.findElement(By.name("websubmit")).click();
	    }

	    
	    void closeBrowser() {
	        driver.quit();
	    }

	     public static void main(String[] args) throws Exception {
           
	    	FacebookSignupTest ob = new FacebookSignupTest();

	        ob.launchBrowser();
	        ob.openCreateAccount();
//	        ob.selectInvalidDOB();
//	        ob.enterInvalidData();
	        ob.clickSignUp();
//	        ob.closeBrowser();
	    }
	}


