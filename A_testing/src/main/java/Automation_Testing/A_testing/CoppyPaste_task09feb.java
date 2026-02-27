package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CoppyPaste_task09feb {
	ChromeDriver driver;
	void launch() {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.facebook.com/r.php/");
}
	void CopyPaste() {
		WebElement e=driver.findElement(By.name("firstname"));
		e.sendKeys("ajay");
		e.sendKeys(Keys.CONTROL+"A");
		e.sendKeys(Keys.CONTROL+"C");
			
		WebElement el=driver.findElement(By.name("lastname"));
		el.sendKeys(Keys.CONTROL+"v");

		
	}
	public static void main(String[] args) {
		CoppyPaste_task09feb o=new CoppyPaste_task09feb();
		o.launch();
		o.CopyPaste();
	}


}
