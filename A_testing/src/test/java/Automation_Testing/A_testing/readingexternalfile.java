package Automation_Testing.A_testing;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class readingexternalfile {
	
	@Test
	void read_file() throws IOException, InterruptedException 
	{
		//Reading external file
		FileReader fr=new FileReader("C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\websites.properties");
	 
		Properties pr=new Properties();		//Reading properties of the file
		pr.load(fr);//it is used to load file to properties
		
	
		 ChromeDriver driver=new ChromeDriver();
		driver.get(pr.getProperty("orangehrm"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
//		driver.quit();
		
		// task
			 // 1 Click Forgot Password
        driver.findElement(By.xpath("//p[text()='Forgot your password? ']")).click();
        Thread.sleep(2000);

        // 2 Verify Reset Password Page
        String resetUrl = driver.getCurrentUrl();
        System.out.println("Reset Page URL: " + resetUrl);

        // Navigate back to Login
        driver.navigate().back();
        Thread.sleep(2000);

        // 3 Navigate to Calculator
        driver.navigate().to("https://www.calculator.net/");
        Thread.sleep(2000);

        // 4 Navigate to SauceDemo
        driver.navigate().to("https://www.saucedemo.com/");
        Thread.sleep(2000);

        // 5 Get Current URL
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        // 6 Print Title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
		
	}
		

}
