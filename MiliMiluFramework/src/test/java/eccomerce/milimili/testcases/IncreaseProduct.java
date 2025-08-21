package eccomerce.milimili.testcases;

import java.time.Duration;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ecommerce.milimilu.baseclass.BaseClass;
import ecommerce.milimilu.objectrepositoryutility.CartPage;
import ecommerce.milimilu.objectrepositoryutility.HomePage;
import ecommerce.milimilu.objectrepositoryutility.ProductsCastPage;
import ecommerce.milimilu.objectrepositoryutility.WomenPage;
import ecommerce.milimilu.webdriverutility.UtilityClassObject;
import ecommerce.milimilu.webdriverutility.WebDriverUtility;

@Listeners(ecommerce.milimilu.listenerutility.ListImpClass.class)

public class IncreaseProduct extends BaseClass {		
		
		@Test
		public void compareCostOfTheProduct() throws InterruptedException
		{
			HomePage hp=new HomePage(driver);
			WomenPage wp=new WomenPage(driver);
			WebDriverUtility wdu=new WebDriverUtility();
			ProductsCastPage pc=new ProductsCastPage(driver);
			CartPage cp=new CartPage(driver);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
			//hp.gethandlePopup().click();
			try {
		    wait.until(ExpectedConditions.elementToBeClickable(wp.getHandlePopup())).click();
			UtilityClassObject.getTest().log(Status.INFO, "successfully Handled Popup");
			}catch(Exception e) {}
			wdu.mousemoveOnElement(driver, wp.getWomenLink());
			
			Thread.sleep(1000);
			wp.getbagsLink().click();
			
			String before=pc.getBeforeCost().getText();
			System.out.println(before);
			UtilityClassObject.getTest().log(Status.INFO, "printed product cost before increase");

			
			wp.clickSpecificDress();
			UtilityClassObject.getTest().log(Status.INFO, "clicked dress link ");

			//System.out.println("clicked one dress");
			//wp.getanybagProduct().click();
			
			cp.getAddToCartBtn().click();
			UtilityClassObject.getTest().log(Status.INFO, "clicked add to cart button");

			//System.out.println("clicked add to cart button");
			
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(pc.getIncreaseSimble())).click();
			//pc.getIncreaseSimble().click();
			//System.out.println("increase product quantity ");
			UtilityClassObject.getTest().log(Status.INFO, "increase product quantity ");

			Thread.sleep(3000);
			String after=pc.getAfterCost().getText();
			System.out.println(after);
			UtilityClassObject.getTest().log(Status.INFO, "printed product cost after increase");

			
			
			
		}
		

}
