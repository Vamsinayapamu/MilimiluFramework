package eccomerce.milimili.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ecommerce.milimilu.baseclass.BaseClass;
import ecommerce.milimilu.objectrepositoryutility.BabyPage;
import ecommerce.milimilu.objectrepositoryutility.CartPage;
import ecommerce.milimilu.objectrepositoryutility.DesignersPage;
import ecommerce.milimilu.objectrepositoryutility.GiftsPage;
import ecommerce.milimilu.objectrepositoryutility.HomePage;
import ecommerce.milimilu.objectrepositoryutility.WomenPage;
import ecommerce.milimilu.webdriverutility.UtilityClassObject;
import ecommerce.milimilu.webdriverutility.WebDriverUtility;

public class IntegrationTest extends BaseClass {
	
	@Test
	public void integration() throws InterruptedException {
		
		WebDriverUtility wdu=new WebDriverUtility();
		WomenPage wp=new WomenPage(driver);
		CartPage cp=new CartPage(driver);
		HomePage hp=new HomePage(driver);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		GiftsPage gp=new GiftsPage(driver);
		DesignersPage dp=new DesignersPage(driver);
		
		
		try {
		wait.until(ExpectedConditions.elementToBeClickable(wp.getHandlePopup())).click();
		UtilityClassObject.getTest().log(Status.INFO, "handle popup ");
		} catch(Exception e) {}
		
		wdu.mousemoveOnElement(driver, dp.getDesignerLink());
		Thread.sleep(2000);
		dp.getMilimiluBtn().click();

		dp.getSelectOneMiliniluProduct().click();
		
		String s1="Kids Bamboo Black T-shirt - There is no planet B";
		String s=dp.getfetchmilimiluProductName().getTagName();
		System.out.println("name : "+s);
		if(s1.contains(s))
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("no");
		}
	}
	
	@Test
	public void integration2() throws InterruptedException
	{
		
		
		
		WebDriverUtility wdu=new WebDriverUtility();
		WomenPage wp=new WomenPage(driver);
		CartPage cp=new CartPage(driver);
		HomePage hp=new HomePage(driver);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		GiftsPage gp=new GiftsPage(driver);
		DesignersPage dp=new DesignersPage(driver);
		BabyPage bp=new BabyPage(driver);
		
		
		try {
		wait.until(ExpectedConditions.elementToBeClickable(wp.getHandlePopup())).click();
		UtilityClassObject.getTest().log(Status.INFO, "handle popup ");
		} catch(Exception e) {}
		
		wdu.mousemoveOnElement(driver, bp.getBabyLink());
		Thread.sleep(2000);
		bp.getToyBtn().click();
		
		bp.getToyProductOne().click();
		String act="₹ 6,474.32 INR";
		
		String exp=bp.getToyProductCost().getText();
		//String s=driver.findElement(By.xpath("//span[text()='₹ 6,474.32 INR']")).getText();
		if(act.contains(exp))
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("no");
		}
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
}
