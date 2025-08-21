package eccomerce.milimili.testcases;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ecommerce.milimilu.baseclass.BaseClass;
import ecommerce.milimilu.objectrepositoryutility.CartPage;
import ecommerce.milimilu.objectrepositoryutility.GiftsPage;
import ecommerce.milimilu.objectrepositoryutility.HomePage;
import ecommerce.milimilu.objectrepositoryutility.WomenPage;
import ecommerce.milimilu.webdriverutility.UtilityClassObject;
import ecommerce.milimilu.webdriverutility.WebDriverUtility;

@Listeners(ecommerce.milimilu.listenerutility.ListImpClass.class)
public class SmokeTest extends BaseClass {
	
	@Test
	public void checkGiftModel() throws InterruptedException
	{
		
		WebDriverUtility wdu=new WebDriverUtility();
		WomenPage wp=new WomenPage(driver);
		CartPage cp=new CartPage(driver);
		HomePage hp=new HomePage(driver);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		GiftsPage gp=new GiftsPage(driver);
		try {
		wait.until(ExpectedConditions.elementToBeClickable(wp.getHandlePopup())).click();
		UtilityClassObject.getTest().log(Status.INFO, "handle popup ");
		} catch(Exception e) {}
		
		wdu.mousemoveOnElement(driver, gp.getGiftsLink());
		Thread.sleep(2000);
		gp.getBabyOption().click();
		UtilityClassObject.getTest().log(Status.INFO, "successfully clicked on baby options");

		String s="Sustainable gifts for baby";
		String verify = gp.getVeryfyGifts().getText();
		
		Assert.assertEquals(s, verify);
		UtilityClassObject.getTest().log(Status.INFO, "Gifts module working fine");
		
	}
	
	@Test
	public void chechMenModel() throws InterruptedException
	{
		WebDriverUtility wdu=new WebDriverUtility();
		WomenPage wp=new WomenPage(driver);
		CartPage cp=new CartPage(driver);
		HomePage hp=new HomePage(driver);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		GiftsPage gp=new GiftsPage(driver);
		
		wait.until(ExpectedConditions.elementToBeClickable(wp.getHandlePopup())).click();
		UtilityClassObject.getTest().log(Status.INFO, "handle popup ");
		
		wdu.mousemoveOnElement(driver, wp.getWomenLink());
		Thread.sleep(2000);
		wp.getbagsLink().click();
		String act="Eco friendly bags and pouches";
		String exp=wp.getwomenText().getText();
		Assert.assertEquals(act, exp);
		UtilityClassObject.getTest().log(Status.INFO, "Women's module working fine");

		
		
		
		
	}
	
	

}
