package ecommerce.milimilu.firsttestcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RemoveProduct {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//open the url
		driver.get("https://milimilu.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")).click();

		//mouse hover the women link
		WebElement gift = driver.findElement(By.xpath("//span[text()='Gifts']"));
		Actions action=new Actions(driver);
		action.moveToElement(gift).perform();
		
		driver.findElement(By.xpath("//div[@id='x-menu_gifts']/descendant::a[text()='Baby']")).click();
		
		driver.findElement(By.xpath("//div[@class='product-card--details']/descendant::p[text()='Baby Girls Pink Romper - Cherry']")).click();
		
		//add to cart button
		driver.findElement(By.xpath("//product-buy-buttons-element[@class='product-buy-buttons--root']/button")).click();

		//remove button
		driver.findElement(By.xpath("(//span[text()='Remove'])[1]")).click();
		
		Thread.sleep(2000);
		String msg=driver.findElement(By.xpath("//span[text()='Your cart is currently empty.']")).getText();
		System.out.println(msg);
		
		driver.quit();
		
	}

}
