package eccomerce.milimili.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ecommerce.milimilu.baseclass.BaseClass;
import ecommerce.milimilu.objectrepositoryutility.BoysPage;
import ecommerce.milimilu.objectrepositoryutility.CartPage;
import ecommerce.milimilu.objectrepositoryutility.HomePage;
import ecommerce.milimilu.objectrepositoryutility.WomenPage;
import ecommerce.milimilu.webdriverutility.UtilityClassObject;
import ecommerce.milimilu.webdriverutility.WebDriverUtility;


@Listeners(ecommerce.milimilu.listenerutility.ListImpClass.class)

public class AddMultipleProducts extends BaseClass {
	
	@Test
	public void multipleProductsAdding() throws InterruptedException
	{
		
		WebDriverUtility wdu=new WebDriverUtility();
		WomenPage wp=new WomenPage(driver);
		CartPage cp=new CartPage(driver);
		HomePage hp=new HomePage(driver);
		BoysPage bp=new BoysPage(driver);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		try {
		wait.until(ExpectedConditions.elementToBeClickable(hp.gethandlePopup())).click();
		UtilityClassObject.getTest().log(Status.INFO, "successfully Handled Popup");
		}catch(Exception e) {}
		wdu.mousemoveOnElement(driver, bp.getBoysLink());
		//Thread.sleep(1000);
		//bp.getClickOnShitsTopsBtn().click();
		wait.until(ExpectedConditions.elementToBeClickable(bp.getClickOnShitsTopsBtn())).click();
		UtilityClassObject.getTest().log(Status.INFO, "successfully clicked on Shirts and Tops option");

		//System.out.println("clicked on Shirts and Tops option");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 500);");
		Thread.sleep(1000);
		bp.getSelectBoyProduct();
		//System.out.println("selected one boy product ");
		UtilityClassObject.getTest().log(Status.INFO, "selected one boy product ");

		cp.getAddToCartBtn();
		//System.out.println("clicked on add to cart button");
		UtilityClassObject.getTest().log(Status.INFO, "clicked on add to cart button");

		Thread.sleep(2000);
		
		//WebElement element = driver.findElement(By.xpath("//button[@class='layout--close']"));
		//bp.getcloseBtn().click();
		Actions action=new Actions(driver);
		action.click().perform();
		
		//System.out.println("close boys popup");
		UtilityClassObject.getTest().log(Status.INFO, "close boys popup after adding product");

		Thread.sleep(2000);
		wdu.mousemoveOnElement(driver, wp.getWomenLink());
		Thread.sleep(2000);
		wp.clickDressesBtn();
		UtilityClassObject.getTest().log(Status.INFO, "clicked on dresses Option");

		//System.out.println("clicked on dresses Option");
		JavascriptExecutor js1=(JavascriptExecutor)driver;
		js1.executeScript("window.scrollBy(0, 500);");
		Thread.sleep(1000);
		wp.getProductLink().click();
		//System.out.println("select on women product");
		UtilityClassObject.getTest().log(Status.INFO, "select on women product");

		cp.cartDetails();
		Thread.sleep(2000);
		String msg=cp.getSuccesMsg().getText();
		System.out.println(msg); 
	}

}
