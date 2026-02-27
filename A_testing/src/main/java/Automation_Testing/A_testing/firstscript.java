package Automation_Testing.A_testing;

import org.openqa.selenium.chrome.ChromeDriver;

public class firstscript {
	
	public static void main(String args[]) throws InterruptedException {
		
		//1.configure webdriver
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\driverresources\\chromedriver.exe");
		System.out.println("1.Configure chromedriver");
		
		//2.Initialize webdriver
		ChromeDriver driver=new ChromeDriver();
		System.out.println("2.Initialize chromedriver");
		
		//3.launch website
		driver.get("https://www.fortunecloudindia.com/");
		System.out.println("3.launch website");
		
		//4.Maximized
		driver.manage().window().maximize();
		System.out.println("4.window maximized");
		
//		task
		//5. get title
		System.out.println(driver.getTitle());
	
		
		//6.Get current url
	
		System.out.println("6.url generated"+driver.getCurrentUrl());
		
		//7. Navigate to another page
		driver.navigate().to("https://www.facebook.com/");
		System.out.println("7.navigated to facebook");
		
		//8.back
		driver.navigate().back();
		Thread.sleep(2000);
		System.out.println("navigated backward");
		
		//forward
		driver.navigate().forward();
		Thread.sleep(2000);
        System.out.println("navigated forward");
		
		//10.Refresh
		driver.navigate().refresh();
		Thread.sleep(2000);
		System.out.println("navigated refresh");
		
		driver.close();
		System.out.println("browser closed");
	}

}
