package ecommerce.milimilu.firsttestcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SmokeSample {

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

		String s1="Sustainable gifts for baby";
		String s=driver.findElement(By.xpath("//h1[text()='Sustainable gifts for baby']")).getText();

		if(s1.contains(s))
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("no");
		}
		
		driver.quit();
	}

}
