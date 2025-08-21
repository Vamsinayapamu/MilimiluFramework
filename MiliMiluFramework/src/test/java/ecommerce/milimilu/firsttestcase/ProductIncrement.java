package ecommerce.milimilu.firsttestcase;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class ProductIncrement {
	
	@Test
	public void increase() throws InterruptedException
	{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// open the url
		driver.get("https://milimilu.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//handle popup
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']"))
				.click();

		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='disclosure--toggle'])[2]")).click();
		
		//click on drop down
        Thread.sleep(2000);
		WebElement ele= driver.findElement(By.xpath
		("//ul[@id='toolbar--region-countryselector']/descendant::span[@data-country=\"Australia\"]"));
		
		Actions action = new Actions(driver);
		action.click(ele).perform();
		
		// mouse hover the women link
		WebElement women = driver.findElement(By.xpath("//span[text()='Women']"));
		//Actions action = new Actions(driver);
		action.moveToElement(women).perform();

		// click on bags options
		driver.findElement(By.xpath("//div[@id='x-menu_women']/descendant::a[text()='Bags']")).click();

		// before add product cost printing
		String beforeAddPrice = driver.findElement(By.xpath("//p[text()='Crossbody bag/waist bag - Sunset']/../../..//span[@class='product--price']")).getText();
		System.out.println("before adding product price : " + beforeAddPrice);

		// click any bag product
		driver.findElement(By.xpath("//p[text()='Crossbody bag/waist bag - Sunset']")).click();

		// click on add to cart button
		driver.findElement(By.xpath("//product-buy-buttons-element[@class='product-buy-buttons--root']/button"))
				.click();

		// click "+" button
		driver.findElement(By.xpath(
				"//div[@class='quantity-selector--container']/descendant::button[@class='quantity-selector--plus']"))
				.click();

		// total cost of the products ofter inrease count
		String afterAddPrice = driver.findElement(By.xpath("//div[@class='cart--totals']/descendant::div[@class='cart--total-price money']")).getText(); 
		System.out.println("after adding product price : " + afterAddPrice);
		
		// find how many products you can added
		Thread.sleep(3000);
//		String count = driver.findElement(By.xpath(
//				"//div[@class='quantity-selector--container']/descendant::input[@class='quantity-selector--input']"))
	//			.getText();
		
		String count=driver.findElement(By.xpath("//input[@value='2']")).getText();
		System.out.println("count of the products : " + count);
		
		driver.quit();

	}

}
