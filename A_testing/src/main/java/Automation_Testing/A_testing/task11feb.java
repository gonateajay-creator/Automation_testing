package Automation_Testing.A_testing;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class task11feb {

		ChromeDriver driver;
		 void launch() {
			 driver=new ChromeDriver();
			 driver.get("https://vinothqaacademy.com/demo-site/");
			 driver.manage().window().maximize();
			  
		 }

	}


