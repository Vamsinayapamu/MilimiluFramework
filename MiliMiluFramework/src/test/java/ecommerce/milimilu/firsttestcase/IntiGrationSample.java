package ecommerce.milimilu.firsttestcase;

import java.time.Duration;

import org.junit.experimental.theories.suppliers.TestedOn;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class IntiGrationSample {

	@Test
	public void first()
	{

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//open the url
		driver.get("https://milimilu.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")).click();

		//mouse hover on baby
		WebElement element = driver.findElement(By.xpath("//span[text()='Designers']"));
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
		
		driver.findElement(By.xpath("(//a[text()='MiliMilu'])[2]")).click();
		
		driver.findElement(By.xpath("//p[text()='Kids Bamboo Black T-shirt - There is no planet B']")).click();
		String actual="Kids Bamboo Black T-shirt - There is no planet B";
		String exp=driver.findElement(By.xpath("//h2[text()='Kids Bamboo Black T-shirt - There is no planet B']")).getText();
		
		if(actual.contains(exp))
		{
			System.out.println("yes");
		}
		else {
			System.out.println("no");
		}
		driver.quit();
	}
	
	@Test
	public void second() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//open the url
		driver.get("https://milimilu.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")).click();

		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//span[text()='Baby']"));
		Actions action=new Actions(driver);
		action.moveToElement(element).perform();
		
		driver.findElement(By.xpath("(//a[text()='Toys'])[1]")).click();
		
		driver.findElement(By.xpath("//p[text()='Organic soft toy - Pink Bunny']")).click();
		String s1="₹ 6,474.32 INR";
		String s=driver.findElement(By.xpath("//span[text()='₹ 6,474.32 INR']")).getText();
		if(s1.contains(s))
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("no");
		}
		
	}

}
