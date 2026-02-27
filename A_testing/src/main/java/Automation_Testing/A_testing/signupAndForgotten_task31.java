package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class signupAndForgotten_task31 {
	
	ChromeDriver driver;//declare chromedriver globally

	void fblaunch() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\driverresources\\chromedriver.exe");
		System.out.println("1.Configure chromedriver");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

	}
	void forgot() {
		
		driver.findElement(By.linkText("Forgotten account")).click();
		driver.findElement(By.id("u_0_6_gA")).sendKeys("123");
		
		
		
	}
	public static void main(String[] args) {
		signupAndForgotten_task31 ob=new signupAndForgotten_task31();
		ob.fblaunch();
		ob.forgot();
		
	}

}
