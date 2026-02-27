package Automation_Testing.A_testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectclass {
	ChromeDriver driver;
	void launch_setup()
	{
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	void practice_form()
	{
		driver.findElement(By.id("name")).sendKeys("jay");
		driver.findElement(By.id("email")).sendKeys("gonate@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9943435678");
		driver.findElement(By.id("textarea")).sendKeys("kothrud");
		driver.findElement(By.id("male")).click();
		driver.findElement(By.id("saturday")).click();
//		driver.findElement(By.id("country")).click();
		//handle dropdown
		Select sel=new Select(driver.findElement(By.id("country")));
		//selectbyindex
		sel.selectByIndex(9);//it will select india
		//selectbyvalue
		sel.selectByValue("canada");
		//selectbyvisible
		sel.selectByVisibleText("India");//nahi zal
	}
	public static void main(String[] args) {
		selectclass ob=new selectclass();
		ob.launch_setup();
		ob.practice_form();
		
	}


}
