package Automation_Testing.A_testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class keyboardactions {
	ChromeDriver driver;
	void launch() {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://testautomationpractice.blogspot.com/");
}
	void search() {
		WebElement se=driver.findElement(By.id("Wikipedia1_wikipedia-search-input"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		//enter key
		se.sendKeys("Softaware Testing");
		se.sendKeys(Keys.ENTER);
	}
	void copypaste() {
		WebElement name=driver.findElement(By.id("name"));
		name.sendKeys("surve");
		name.sendKeys(Keys.CONTROL+"A");
		name.sendKeys(Keys.CONTROL+"C");
		
		WebElement mail=driver.findElement(By.id("email"));
		mail.sendKeys(Keys.CONTROL+"V");
	}
	void delete() throws InterruptedException {
		WebElement se=driver.findElement(By.id("Wikipedia1_wikipedia-search-input"));
		Thread.sleep(1000);
		se.sendKeys("Sql");
		se.sendKeys(Keys.CONTROL+"A");
		se.sendKeys(Keys.DELETE);

		}
	
	public static void main(String[] args) throws InterruptedException {
		keyboardactions k=new keyboardactions();
		k.launch();
		k.search();
		k.copypaste();
		k.delete();
	}


}
