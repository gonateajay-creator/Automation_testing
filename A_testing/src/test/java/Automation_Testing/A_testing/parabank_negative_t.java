package Automation_Testing.A_testing;

	import org.openqa.selenium.By;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.Test;

	public class parabank_negative_t extends launch_parabank {
		
		@AfterSuite
		void method1() {
		driver.findElement(By.id("customer.firstName")).sendKeys("12345");
		driver.findElement(By.id("customer.lastName")).sendKeys("     ");
		
		driver.findElement(By.id("customer.address.street")).sendKeys("%$#@");
		driver.findElement(By.id("customer.address.city")).sendKeys("p u n e");
		
		
		driver.findElement(By.id("customer.address.state")).sendKeys("mahrashtra345422");
		driver.findElement(By.id("customer.address.zipCode")).sendKeys("34__jj__75");
		
		driver.findElement(By.id("customer.phoneNumber")).sendKeys("345366535252425");
		driver.findElement(By.id("customer.ssn")).sendKeys("345366535252425");
		
		}
		
		@AfterTest
		void method2() {
			driver.findElement(By.id("customer.username")).sendKeys("$#@%&");
			driver.findElement(By.id("customer.password")).sendKeys("3------5");
			driver.findElement(By.id("repeatedPassword")).sendKeys("3------5");
			
			driver.findElement(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")).click();
		}

	}


