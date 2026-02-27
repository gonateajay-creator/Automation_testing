package Automation_Testing.A_testing;

import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBlogspot {
	ChromeDriver driver;
	
	public void launch()
	{
		driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

	}

}
