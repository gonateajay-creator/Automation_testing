package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatorsineselenium {
	//xpath and cssselector
	ChromeDriver driver;
	void launch_setup()
	{
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
	}
	void xpath_locator() throws InterruptedException
	{
		//1.//tagname[@attribute='value']
//		driver.findElement(By.xpath("//a[@id='signin2']")).click();
//		driver.findElement(By.xpath("//input[@id='sign-username']")).sendKeys("ajay");
//		driver.findElement(By.xpath("//input[@id='sign-password']")).sendKeys("jay123");
//		driver.findElement(By.xpath("//button[@onclick='register()']")).click();
//		Thread.sleep(2000);n 

		//.2//parenttagname/childtagname
		//		driver.findElement(By.xpath("//li/a')).click();
		
		//3.//tagname
//		Thread.sleep(4000);
//		driver.findElement(By.xpath("//img")).click();
		
		//4.//tagname[text()='value'
		Thread.sleep(4000);

//		driver.findElement(By.xpath("//a[text()='Samsung galaxy s6']")).click();
		
		//5.//tagname[contains(text(),'value')]
//		driver.findElement(By.xpath("//a[contains(text(),'Samsung galaxy s6')]")).click();
		//6.//tagname[contains(@attribute,'value'0]
	}
	void css_locator() throws InterruptedException
	{
		//1.tagname[attribute='value']
//		driver.findElement(By.cssSelector("a[id='login2']")).click();
//		driver.findElement(By.cssSelector("input[id='loginusername']")).sendKeys("ajay");
//		driver.findElement(By.cssSelector("input[id='loginpassword']")).sendKeys("jay123");
//		driver.findElement(By.cssSelector("button[onclick='logIn()']")).click();
		
		//2.tagname#idvalue
		//driver.findElement(By.cssSelector("a#login2")).click();
		
		//3.tagname.classname
//		driver.findElement(By.cssSelector("a.nav-link")).click();
		//4.tagname
//		driver.findElement(By.cssSelector("img")).click();
		//5.tagname[attributr*='value']
		Thread.sleep(4000);

		driver.findElement(By.cssSelector("img[height*='50']")).click();
		//6.tagname[attribute^='value']
		
				//7.tagname[attribute$='value']
				//8tagname.classname[attribute='value']

		
		
	}
	public static void main(String[] args) throws InterruptedException {
		locatorsineselenium ob=new locatorsineselenium();
		ob.launch_setup();
//		ob.xpath_locator();
		ob.css_locator();
	}

}
