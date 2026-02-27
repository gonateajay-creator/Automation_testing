package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoblazeChrome_task {
	
public static void main(String args[]) throws InterruptedException {
		
		//Configur webdriver
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\driverresources\\chromedriver.exe");
		System.out.println("1.Configure chromedriver");
		
		//2.Initialize webdriver
		ChromeDriver driver=new ChromeDriver();
		System.out.println("2.Initialize chromedriver");
		
	    driver.get("https://www.demoblaze.com/");
		System.out.println("3.launch website");

		driver.manage().window().maximize();
		System.out.println("Window maximize");

		driver.findElement(By.id("signin2")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("sign-username")).sendKeys("ajay");
		Thread.sleep(2000);

		driver.findElement(By.id("sign-password")).sendKeys("ajay123");
		Thread.sleep(2000);
		
//		driver.close();
		
		
		

	    
	    		
}

}
