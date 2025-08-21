package eccomerce.milimili.testcases;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ecommerce.milimilu.baseclass.BaseClass;
import ecommerce.milimilu.objectrepositoryutility.CartPage;
import ecommerce.milimilu.objectrepositoryutility.HomePage;
import ecommerce.milimilu.objectrepositoryutility.SearchingPage;
import ecommerce.milimilu.webdriverutility.UtilityClassObject;

@Listeners(ecommerce.milimilu.listenerutility.ListImpClass.class)
public class AddProductUsingSearchBar extends BaseClass {
	
	@Test
	public void selectProduct() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		HomePage hp=new HomePage(driver);
		SearchingPage sp=new SearchingPage(driver);
		CartPage cp=new CartPage(driver);
		
		
		try {
		WebElement popup = hp.gethandlePopup();
		wait.until(ExpectedConditions.elementToBeClickable(popup)).click();
		UtilityClassObject.getTest().log(Status.INFO, "successfully Handled Popup");
		}catch(Exception e) {}
		
		hp.getSearchBtn().click();
		UtilityClassObject.getTest().log(Status.INFO, "Click on search bar ");

		sp.selectOneTshirt("t-shirts for men");
		UtilityClassObject.getTest().log(Status.INFO, "select one product for men t-shirt");

		cp.getAddToCartBtn().click();
		UtilityClassObject.getTest().log(Status.INFO, "successfully clicked on add to cart button");

		
		Thread.sleep(2000);
		String msg=cp.getSuccesMsg().getText();
		System.out.println(msg);
		UtilityClassObject.getTest().log(Status.INFO, "successfully added product to the cart");

		
	}

}
