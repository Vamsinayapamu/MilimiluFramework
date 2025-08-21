package ecommerce.milimilu.firsttestcase;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import ecommerce.milimilu.baseclass.BaseClass;
import ecommerce.milimilu.objectrepositoryutility.CartPage;
import ecommerce.milimilu.objectrepositoryutility.WomenPage;
import ecommerce.milimilu.webdriverutility.WebDriverUtility;

public class OneProductAddToCart extends BaseClass {
	
	@Test
	public void addWomenDress() throws InterruptedException
	{
		WebDriverUtility wdu=new WebDriverUtility();
		WomenPage wp=new WomenPage(driver);
		CartPage cp=new CartPage(driver);
		
		wp.getHandlePopup().click();
		wdu.mousemoveOnElement(driver, wp.getWomenLink());
		wp.clickDressesBtn();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 500);");
		wp.getProductLink().click();
		
		cp.cartDetails();
		Thread.sleep(2000);
		String msg=cp.getSuccesMsg().getText();
		System.out.println(msg);
		
	}

}
