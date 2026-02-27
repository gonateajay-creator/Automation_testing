package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class fileupload extends launch_demoreg{
	
	void file() throws InterruptedException
	{
		WebElement image=driver.findElement(By.id("imagesrc"));
		image.sendKeys("C:\\Users\\ajay gonate\\OneDrive\\Desktop\\practise\\flipcartdashboard.jpg");
		Thread.sleep(2000);
		driver.close();
	}
	public static void main(String[] args) throws InterruptedException {
		fileupload f=new fileupload();
		f.demo_website();
		f.file();
	}
	

}
