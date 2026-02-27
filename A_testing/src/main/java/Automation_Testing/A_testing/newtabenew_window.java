package Automation_Testing.A_testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class newtabenew_window {
	ChromeDriver driver;
	void launch() {
	 driver=new ChromeDriver();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	 driver.get("https://testautomationpractice.blogspot.com/");
	 
	}
	void newtb() {
		WebElement ne=driver.findElement(By.tagName("body"));
		ne.sendKeys(Keys.CONTROL+"t");
		driver.navigate().to("https://www.unipune.ac.in/");
		
	    driver.switchTo().newWindow(WindowType.TAB);//Using new window
	    driver.navigate().to("http://fortunecloudindia.com/");
		
	}
	void newwindow() {
//		driver.switchTo()
	}
	public static void main(String[] args) {
		newtabenew_window o=new newtabenew_window();
		o.launch();
		o.newtb();
		
	}

}
