package Automation_Testing.A_testing;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class filp_Site {
	ChromeDriver driver;
	void launch() throws InterruptedException {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.flipkart.com/");
	 Thread.sleep(5000);

}
	void screen_shot() throws IOException {
		
		File ts=driver.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\ajay gonate\\OneDrive\\Desktop\\practise\\flipcartdashboard.jpg");
		FileHandler.copy(ts, dest);
	}
	void partial_ss() throws IOException {
		WebElement image=driver.findElement(By.xpath("//img[@alt='FLIPKART']"));
		File src=image.getScreenshotAs(OutputType.FILE);
		File dest=new File("/C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\image.jpg");
		FileHandler.copy(src, dest);
		
	}


	public static void main(String[] args) throws IOException, InterruptedException {
		filp_Site o=new filp_Site();
		o.launch();
		o.screen_shot();
		o.partial_ss();
	}
}
