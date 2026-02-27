package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class regform_test extends task11feb{
	void regist_form() throws InterruptedException {
		 driver.findElement(By.id("vfb-5")).sendKeys("ajay");
		 driver.findElement(By.id("vfb-7")).sendKeys("G");
		 driver.findElement(By.id("vfb-31-1")).click();
		 driver.findElement(By.id("vfb-20-0")).click();
		 
		 driver.findElement(By.id("vfb-13-address")).sendKeys("Morve");
		 driver.findElement(By.id("vfb-13-address-2")).sendKeys("pune,kothrud");
		 driver.findElement(By.id("vfb-13-city")).sendKeys("");
		 driver.findElement(By.id("vfb-13-state")).sendKeys("Mharashtra");
		 
		 driver.findElement(By.id("vfb-13-zip")).sendKeys("411038");
		 
		 driver.findElement(By.xpath("//span[@aria-haspopup='true']")).click();
		 WebElement el=driver.findElement(By.xpath("//input[@spellcheck='false']"));
		 el.sendKeys("india");
		 el.sendKeys(Keys.ENTER);
		 
		driver.findElement(By.id("vfb-14")).sendKeys("gonateajay@gmail.com");
		WebElement al=driver.findElement(By.id("vfb-18"));
		al.sendKeys("09/29/2003");
		al.sendKeys(Keys.ENTER);
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"item-vfb-16\"]/span[1]/span/span[1]/span/span[2]")).click();
	    WebElement  ae=driver.findElement(By.xpath("//input[@spellcheck='false']"));
	    ae.sendKeys("04");
	    ae.sendKeys(Keys.ENTER);
	    
	    driver.findElement(By.xpath("//*[@id=\"item-vfb-16\"]/span[2]/span/span[1]/span/span[2]")).click();
	    WebElement ac=driver.findElement(By.xpath("//input[@spellcheck='false']"));
	    ac.sendKeys("40");
	    ac.sendKeys(Keys.ENTER);
	    
	    driver.findElement(By.id("vfb-19")).sendKeys("9923338151");
	    driver.findElement(By.id("vfb-23")).sendKeys("my name is ajay");
	    
	    driver.findElement(By.name("vfb-3")).sendKeys("55");
	   
	    WebElement ad= driver.findElement(By.id("vfb-4"));
	    ad.sendKeys(Keys.ENTER);
	   
}
	public static void main(String[] args) throws InterruptedException {
		regform_test o=new regform_test();
		o.launch();
		o.regist_form();
	}
}
