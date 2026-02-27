package Automation_Testing.A_testing;

import org.openqa.selenium.chrome.ChromeDriver;

public class task_28jan {
	
	public static void main(String args[]) {
		
		//Configur webdriver
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\driverresources\\chromedriver.exe");
		System.out.println("1.Configure chromedriver");
		
		//2.Initialize webdriver
		ChromeDriver driver=new ChromeDriver();
		System.out.println("2.Initialize chromedriver");
		
		driver.get("https://unipune.ac.in/?ios/default.htm");
		System.out.println("3.launch website");
		
		System.out.println(	driver.getTitle());
		
		
		driver.navigate().to("https://www.myntra.com/");
		System.out.println("4.navigated to myntraa");
		
		driver.navigate().to("https://www.nykaa.com/");
		System.out.println("5.navigate");
		
		System.out.println(driver.getCurrentUrl());
		
		



	}

}
