package eccomerce.milimili.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ecommerce.milimilu.baseclass.BaseClass;
import ecommerce.milimilu.listenerutility.ListImpClass;
import ecommerce.milimilu.objectrepositoryutility.CartPage;
import ecommerce.milimilu.objectrepositoryutility.HomePage;
import ecommerce.milimilu.objectrepositoryutility.WomenPage;
import ecommerce.milimilu.webdriverutility.UtilityClassObject;
import ecommerce.milimilu.webdriverutility.WebDriverUtility;

@Listeners(ecommerce.milimilu.listenerutility.ListImpClass.class)
public class OneProductAddToCart extends BaseClass {
	
	@Test
	public void addWomenDress() throws InterruptedException
	{
		WebDriverUtility wdu=new WebDriverUtility();
		WomenPage wp=new WomenPage(driver);
		CartPage cp=new CartPage(driver);
		HomePage hp=new HomePage(driver);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		try {
		wait.until(ExpectedConditions.elementToBeClickable(wp.getHandlePopup())).click();
		UtilityClassObject.getTest().log(Status.INFO, "handle popup ");
		}catch(Exception e) {}
		String s="Women dresses";
		wdu.mousemoveOnElement(driver, wp.getWomenLink());
		Thread.sleep(1000);
		wp.clickDressesBtn();
		String s1=driver.findElement(By.xpath("//h1[text()='Women dresses']")).getText();
		
		Assert.assertTrue(s.contains(s1));
		UtilityClassObject.getTest().log(Status.INFO, "Successfully login womens page ");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 500);");
		Thread.sleep(1000);
		wp.getProductLink().click();
		UtilityClassObject.getTest().log(Status.INFO, "clicked one product link ");

		cp.cartDetails();
		Thread.sleep(3000);
		String msg=cp.getSuccesMsg().getText();
		System.out.println(msg);
		
	}

}
