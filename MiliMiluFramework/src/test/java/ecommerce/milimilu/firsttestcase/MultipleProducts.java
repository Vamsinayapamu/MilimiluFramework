package ecommerce.milimilu.firsttestcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleProducts {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//open the url
		driver.get("https://milimilu.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")).click();

		//mouse hover the women link
		WebElement women = driver.findElement(By.xpath("//span[text()='Boys']"));
		Actions action=new Actions(driver);
		action.moveToElement(women).perform();
		
		driver.findElement(By.xpath("//div[@id='x-menu_boys']/descendant::a[text()='Shirts & Tops']")).click();
		driver.findElement(By.xpath("//p[text()='Kids Bamboo vanilla T-shirt - There is no planet B']")).click();
		
		WebElement element = driver.findElement(By.xpath("//div[@class='radios--container']/label[@data-text='8-10 years']"));

		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		
		
		//select size
		//driver.findElement(By.xpath("//div[@class='radios--container']/label[@data-text='8-10 years']")).click();
		
		//add to cart button
		driver.findElement(By.xpath("//product-buy-buttons-element[@class='product-buy-buttons--root']/button")).click();

		//get success msg
		String succesMsg = driver.findElement(By.xpath("//div[text()='Congratulations! You qualify for free shipping.']")).getText();
		System.out.println(succesMsg);
		driver.quit();
		
		
		
	}

}
