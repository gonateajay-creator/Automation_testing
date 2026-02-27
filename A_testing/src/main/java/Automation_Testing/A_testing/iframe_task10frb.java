package Automation_Testing.A_testing;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class iframe_task10frb {
	    ChromeDriver driver;

	    void launch() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.automationtesting.in/Frames.html");
	    }

	    void frame() {
           driver.findElement(By.linkText("Iframe with in an Iframe")).click();

	       WebElement outerFrame = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
	       driver.switchTo().frame(outerFrame);

	       WebElement innerFrame = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
	       driver.switchTo().frame(innerFrame);
	       
	        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("ajay");

	    }
	    public static void main(String[] args) {
	    	iframe_task10frb o = new iframe_task10frb();
	        o.launch();
	        o.frame();
	    }
	}


