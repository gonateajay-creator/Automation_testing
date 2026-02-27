package Automation_Testing.A_testing;

import org.openqa.selenium.By;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleKeyb_task2nd {
	
	ChromeDriver driver;
	void launch() {
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.bing.com/search?q=Google&filters=ufn%3a%22Google%22+sid%3a%22f39b29ec-05ee-d6cb-3070-ddaa0fb00ee0%22&asbe=EP&form=WSBEDG&qs=MB&cvid=f9de569f34d445b1ba88ee417dd1182c&pq=goo&cc=IN&setlang=en-US&nclid=43463668A978C95868F4A1F52A54870B&ts=1770655132324&PC=WSBQUF");

	}
		void search() {
			WebElement input=driver.findElement(By.id("sb_form_q"));
			input.sendKeys("rohit sharma");
			input.sendKeys(Keys.ENTER);;

		}
		public static void main(String[] args) {
			GoogleKeyb_task2nd o=new GoogleKeyb_task2nd();
			o.launch();
			o.search();
		}
	}


