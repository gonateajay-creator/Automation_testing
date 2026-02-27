package Automation_Testing.A_testing;

	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.Select;

	public class BlogspotTask1 extends LaunchBlogspot {

		void color_test() {
			Select color = new Select(driver.findElement(By.id("colors")));
			color.selectByValue("blue");
		}

		void sorted_list() {
			Select animal = new Select(driver.findElement(By.id("animals")));
			
			animal.selectByValue("lion");
		}

		void datepicker() {
			WebElement date1 = driver.findElement(By.id("datepicker"));
			date1.sendKeys("02/17/2026");
			date1.sendKeys(Keys.ENTER);

			WebElement date2 = driver.findElement(By.id("txtDate"));
			date2.sendKeys("03/17/2026");
			date2.sendKeys(Keys.ENTER);

			WebElement date3 = driver.findElement(By.id("start-date"));
			date3.sendKeys("21/01/2025");
			date3.sendKeys(Keys.ENTER);

			WebElement date4 = driver.findElement(By.id("end-date"));
			date4.sendKeys("21/12/2025");
			date4.sendKeys(Keys.ENTER);

			driver.findElement(By.className("submit-btn")).click();

		}

		void upload_files() {
			driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\ajay gonate\\Downloads\\resume (1).pdf");
			driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();

			driver.findElement(By.id("multipleFilesInput")).sendKeys("C:\\Users\\ajay gonate\\Downloads\\icons8-linkedin-30.png");
			driver.findElement(By.id("multipleFilesInput")).sendKeys("C:\\Users\\ajay gonate\\Downloads\\PngItem_1127587.png");
			driver.findElement(By.xpath("//button[text()='Upload Multiple Files']")).click();

		}

		void static_table() {
			List<WebElement> st = driver.findElements(By.id("HTML12"));
			for (WebElement lt : st) {
				System.out.println(lt.getText());
				System.out.println("-------------------------------------------------------------");
			}
		}

		void dynamic_table() {
			List<WebElement> dt = driver.findElements(By.id("HTML1"));
			for (WebElement li : dt) {
				System.out.println(li.getText());

			}
		}

		public static void main(String[] args) {
			BlogspotTask1 ob = new BlogspotTask1();
			ob.launch();
			ob.color_test();
			ob.sorted_list();
			ob.datepicker();
			ob.upload_files();
			ob.static_table();
			ob.dynamic_table();

		}
	}

