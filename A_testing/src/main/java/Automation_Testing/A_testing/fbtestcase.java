package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
 
public class fbtestcase {
	
	ChromeDriver driver;//declare chromedriver globally
	//int a;
	
	void launch_fb()
	{
		driver=new ChromeDriver();
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\driverresources\\chromedriver.exe");
		System.out.println("1.Configure chromedriver");
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	void invalid_login()
	{
//		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\driverresources\\chromedriver.exe");
//		System.out.println("1.Configure chromedriver");
		
		//2.Initialize webdriver
//		ChromeDriver driver=new ChromeDriver();
		System.out.println("2.Initialize chromedriver");

//		driver=new ChromeDriver();
//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
		
		//uing ID locatore finding email textbox
		driver.findElement(By.id("email")).sendKeys("ajay@gmail.com");
		
		
		driver.findElement(By.id("pass")).sendKeys("jay123");
		
		driver.findElement(By.name("login")).click();
		System.out.println("test fb login using ID");

	}
	void invalidlogin_usingName()
	{
		
//		ChromeDriver driver=new ChromeDriver();
		System.out.println("2.Initialize chromedriver");

//		driver=new ChromeDriver();

//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
		//using name locator
		driver.findElement(By.name("email")).sendKeys("jay@123gmail.com");
		driver.findElement(By.name("pass")).sendKeys("jk123");
		
		driver.findElement(By.name("login")).click();
		System.out.println("test fb login using ID");

		}
	
	void tag_name() {
		driver.findElement(By.id("pass")).sendKeys("123123");
		driver.findElement(By.tagName("button")).click();
		System.out.println("test fb login using TAGNAME");
	}
	void forget_pass()
	{
		driver.findElement(By.linkText("Forgotten account?")).click();
		driver.navigate().back();
	}
	void partial_linktext() {
		driver.findElement(By.partialLinkText("Forgotten")).click();
	}
	void classname() {
		
	}
	public static void main(String args[]) {
		fbtestcase ob = new fbtestcase();
//		ob.invalid_login();
//		ob.invalidlogin_usingName();
//		ob.tag_name();
		ob.launch_fb();
//		ob.forget_pass();
//		ob.partial_linktext();
		
		
	}

}
