package Automation_Testing.A_testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demotask10 {
	ChromeDriver driver;
	void launch() {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	 driver.get("https://demo.automationtesting.in/Frames.html");
}
	
		void frame() {
		WebElement name=driver.findElement(By.id("singleframe"));
		driver.switchTo().frame(name);
		driver.findElement(By.tagName("input")).sendKeys("jaydev");
		
		



}
	public static void main(String[] args) throws InterruptedException {
		demotask10 o=new demotask10();
		o.launch();

		o.frame();
	}
}
