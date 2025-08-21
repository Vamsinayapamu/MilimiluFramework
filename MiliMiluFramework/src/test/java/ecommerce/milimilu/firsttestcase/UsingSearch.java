package ecommerce.milimilu.firsttestcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSearch {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		//open the url
		driver.get("https://milimilu.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//handle popup
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")).click();

		Thread.sleep(3000);
		//Click on the search bar.
		driver.findElement(By.xpath("//nav[@class='header--secondary-nav']/button")).click();
		
		//Enter "t-shirts for men"
		driver.findElement(By.xpath("//input[@id='search_input']")).sendKeys("t-shirts for men", Keys.ENTER);
		
		//select the product
		driver.findElement(By.xpath("//p[text()='Organic cotton men T-shirt with Lemon']")).click();

		//select the size
		driver.findElement(By.xpath("//div[@class='radios--container']/label[@data-text='L']")).click();
		
		//click add to card button
		driver.findElement(By.xpath("//product-buy-buttons-element[@class='product-buy-buttons--root']/button")).click();
		
		//print success msg
		String succesMsg = driver.findElement(By.xpath("//div[text()='Congratulations! You qualify for free shipping.']")).getText();
		System.out.println(succesMsg);
		driver.quit();
		
		

	}

}
