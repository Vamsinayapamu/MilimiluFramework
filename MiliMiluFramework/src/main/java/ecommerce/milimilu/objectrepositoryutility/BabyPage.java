package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BabyPage {

	
	WebDriver driver;
	public BabyPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Baby']")
	WebElement babyLink;
	
	@FindBy(xpath="(//a[text()='Toys'])[1]")
	WebElement toyBtn;
	
	@FindBy(xpath="//p[text()='Organic soft toy - Pink Bunny']")
	WebElement toyProductOne;
	
	@FindBy(xpath="//span[text()='₹ 6,474.32 INR']")
	WebElement toyProductCost;
	
	public WebElement getBabyLink() {
		return babyLink;
	}

	public WebElement getToyBtn() {
		return toyBtn;
	}

	public WebElement getToyProductOne() {
		return toyProductOne;
	}

	public WebElement getToyProductCost() {
		return toyProductCost;
	}
	
	
	
}
