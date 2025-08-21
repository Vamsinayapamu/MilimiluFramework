package ecommerce.milimilu.firsttestcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SampleTest {

	
		@Test
		public void addproduct()
		{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//open the url
		driver.get("https://milimilu.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")).click();

		//mouse hover the women link
		WebElement women = driver.findElement(By.xpath("//span[text()='Women']"));
		Actions action=new Actions(driver);
		action.moveToElement(women).perform();
		
		//click on dresses link
		driver.findElement(By.xpath("//div[@id='x-menu_women']/div/ul//a[text()='Dresses']")).click();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 500);");
		driver.findElement(By.xpath("//p[text()='Women black linen dress - Button']")).click();
		
		driver.findElement(By.xpath("//div[@class='radios--container']/label[@data-text='L']")).click();
		
		//click on add to cart button
		driver.findElement(By.xpath("//product-buy-buttons-element[@class='product-buy-buttons--root']/button")).click();
		
		//get the successful message
		 String succesMsg = driver.findElement(By.xpath("//div[text()='Congratulations! You qualify for free shipping.']")).getText();
		System.out.println(succesMsg);
		driver.quit();
		//chekout button
		//driver.findElement(By.xpath("//div[@class=\"cart--summary\"]/button")).click();

	}

}
