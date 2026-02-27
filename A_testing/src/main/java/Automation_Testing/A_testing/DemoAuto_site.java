package Automation_Testing.A_testing;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class DemoAuto_site {

	
		ChromeDriver driver;
		void launch() {
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://demo.automationtesting.in/Register.html");
	}
		void mouse_hover() throws InterruptedException
		{
			Actions over=new Actions(driver);
			over.moveToElement(driver.findElement(By.linkText("SwitchTo"))).build().perform();
			driver.findElement(By.linkText("Alerts")).click();
			driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
			 Alert al=driver.switchTo().alert();
			 Thread.sleep(2000);
			 al.accept();
			
			 
			 driver.findElement(By.linkText("Alert with OK & Cancel")).click();
			 driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
			 Alert al2=driver.switchTo().alert();
			 Thread.sleep(2000);
			 al2.accept();
			 
			 driver.findElement(By.linkText("Alert with OK & Cancel")).click();
			 driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
			 Thread.sleep(2000);
			 al2.dismiss();
			 
			 driver.findElement(By.linkText("Alert with Textbox")).click();
			 driver.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
			 Alert al3=driver.switchTo().alert();
			 al3.sendKeys("ajay gonate");
			 al3.accept();
		}
		public static void main(String[] args) throws InterruptedException {
			DemoAuto_site o=new DemoAuto_site();
			o.launch();
			o.mouse_hover();
		}
	}

