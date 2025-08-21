package ecommerce.milimilu.firsttestcase;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import ecommerce.milimilu.baseclass.BaseClass;

public class OpenApp extends BaseClass{
	
	@Test
	public void lunchApp()
	{
		System.out.println("success");
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")).click();
	}

}
