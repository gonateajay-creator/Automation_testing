package Automation_Testing.A_testing;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class dataproviderannotation {
  @Test(dataProvider = "data")
  public void f(String uname, String pass) throws InterruptedException {
	  ChromeDriver driver=new ChromeDriver();
	  driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.findElement(By.id("user-name")).sendKeys("problem_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

//        Thread.sleep(2000);
        
//        driver.findElement(By.id("react-burger-menu-btn")).click();
//        Thread.sleep(1000);
//        driver.findElement(By.id("logout_sidebar_link")).click();

//        driver.close();
		
  }

  @DataProvider
  public Object[][] data() {
    return new Object[][] {
      new Object[] { "standard_user", "secret_sauce" },
      new Object[] { "problem_user", "secret_sauce" },
    };
  }
}
