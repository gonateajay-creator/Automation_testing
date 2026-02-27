package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

//Using edgebrowser
public class google_keyboardtask {
	EdgeDriver driver;
	void launch() {
	 driver=new EdgeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.google.com/");

}
	void search() {
		WebElement input=driver.findElement(By.id("APjFqb"));
		input.sendKeys("rohit sharma");
		input.sendKeys(Keys.ENTER);;

	}
	public static void main(String[] args) {
		google_keyboardtask o=new google_keyboardtask();
		o.launch();
		o.search();
	}
}