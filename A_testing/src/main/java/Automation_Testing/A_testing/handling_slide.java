package Automation_Testing.A_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class handling_slide {
	ChromeDriver driver;
	void launch() {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://testautomationpractice.blogspot.com/");
}

	void leftslider() {
		WebElement left=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
		Actions ac=new Actions(driver);
		ac.dragAndDropBy(left, 120, 0).build().perform();
	}
	//task09feb	
	//
		void rightslider() {
		WebElement right=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[2]"));

		Actions a=new Actions(driver);
		a.dragAndDropBy(right, -100, 0).build().perform();

	}
	public static void main(String[] args) {
		handling_slide h=new handling_slide();
		h.launch();
//		h.leftslider();
		h.rightslider();
	}

}
