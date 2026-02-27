package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class hrem_task {
	ChromeDriver driver;
	void launch_setup()
	{
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	void xpath_locator()
	{
		//1.//tagname[@attribute='value']  

		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("ajay123");
//				driver.findElement(By.xpath("//a[@id='signin2']")).click();)
		
	}
	void css_locator() throws InterruptedException
	{
		//1.tagname[attribute='value']

		driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("ajay123");
		Thread.sleep(2000);
	}


public static void main(String[] args) throws InterruptedException
{
	hrem_task ob=new hrem_task();
	ob.launch_setup();
//	ob.xpath_locator();
	ob.css_locator();
	
}
}
