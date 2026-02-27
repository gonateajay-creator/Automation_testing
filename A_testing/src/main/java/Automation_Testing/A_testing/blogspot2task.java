package Automation_Testing.A_testing;

	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.Select;

	public class blogspot2task extends LaunchBlogspot{

		void pagination_table() {
			driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input")).click();
			driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
			driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();

		}

//		void svg_elements(){
//			List<WebElement> svg=driver.findElements(By.xpath("//*[@id=\"HTML14\"]/div[1]/div/svg[1]/circle"));
//			for(WebElement li:svg) {
//				System.out.println(li.getText());	
//			}
//		}

		void drop_down() {

			//driver.findElement(By.xpath("//*[@id=\"HTML17\"]/h2"));

			WebElement dropdown = driver.findElement(By.id("comboBox"));
			dropdown.click();

			dropdown.sendKeys("Item 12");
			dropdown.sendKeys(Keys.ENTER);

		}

		void label() {

			List<WebElement> mobile = driver.findElements(By.className("mobiles"));
			for (WebElement li : mobile) {
				System.out.println(li.getText());
			}

			WebElement laptop = driver.findElement(By.className("laptops"));
			driver.findElement(By.id("apple")).click();
			driver.navigate().back();

			WebElement brokenlinks = driver.findElement(By.id("broken-links"));
			driver.findElement(By.linkText("Errorcode 400")).click();
			driver.navigate().back();

		}

		void shadowdom() throws InterruptedException {
			WebElement bg = driver.findElement(By.linkText("Blog"));
			bg.click();
			driver.navigate().back();

			driver.findElement(By.xpath("//*[@id=\"shadow_host\"]//input[2]")).sendKeys("testing");
			
			WebElement yt = driver.findElement(By.linkText("Youtube"));
			yt.click();
			driver.navigate().back();

		}

		void form() {
			driver.findElement(By.id("HTML6"));
			driver.findElement(By.id("input1")).sendKeys("python");
			driver.findElement(By.id("btn1")).click();

			driver.findElement(By.id("input2")).sendKeys("java");
			driver.findElement(By.id("btn2")).click();

			driver.findElement(By.id("input3")).sendKeys("testing");
			driver.findElement(By.id("btn3")).click();

		}

		void footerlink() throws InterruptedException {
			driver.findElement(By.id("PageList1"));
			Thread.sleep(2000);
			driver.findElement(By.linkText("Hidden Elements & AJAX")).click();
		}

		public static void main(String[] args) throws InterruptedException {
			blogspot2task ob = new blogspot2task();
			ob.launch();
			ob.pagination_table();
			//ob.svg_elements();
			ob.drop_down();
			ob.label();
			ob.shadowdom();
			ob.form();
			ob.footerlink();

		}
	}

