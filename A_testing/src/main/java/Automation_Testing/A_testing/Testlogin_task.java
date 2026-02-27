package Automation_Testing.A_testing;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testlogin_task {

		ChromeDriver driver;
		void launch() {
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://practicetestautomation.com/practice-test-login/");
	}
		void valid_lagin() {
			driver.findElement(By.id("username")).sendKeys("student");
			driver.findElement(By.id("password")).sendKeys("Password123");
			driver.findElement(By.id("submit")).click();
		}
		
		void invalid_username() {
			driver.findElement(By.id("username")).sendKeys("Ajay");
			driver.findElement(By.id("password")).sendKeys("Password123");
			driver.findElement(By.id("submit")).click();
		}
		void invalid_password() {
			driver.findElement(By.id("username")).sendKeys("student");
			driver.findElement(By.id("password")).sendKeys("Pass");
			driver.findElement(By.id("submit")).click();
		}
		
		public static void main(String[] args) {
			 Testlogin_task o=new Testlogin_task ();
			 o.launch();
//			 o.valid_lagin();
		 o.invalid_username();
//			 o.invalid_password();
		}
	}


