package Automation_Testing.A_testing;

	import java.time.Duration;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	public class launch_parabank {
		ChromeDriver driver;
		
		
		@Test
		void launch() {
			driver=new ChromeDriver();
			driver.get("https://parabank.parasoft.com/parabank/register.htm");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			
		}

	}


