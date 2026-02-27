package Automation_Testing.A_testing;

	import org.openqa.selenium.WebDriver;

	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	public class priority {
	

		@Test(groups = {"smoke"})
		void openg()
		{
			WebDriver driver= new ChromeDriver();
			driver.get("https://testautomationpractice.blogspot.com/");
			System.out.println("hello this is Testng");
		}
	}





