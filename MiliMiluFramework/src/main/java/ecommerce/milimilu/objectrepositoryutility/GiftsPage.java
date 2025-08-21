package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GiftsPage {
	
	WebDriver driver;
	public GiftsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	@FindBy(xpath="//span[text()='Gifts']")
	private WebElement giftsLink;
	
	@FindBy(xpath="//div[@id='x-menu_gifts']/descendant::a[text()='Baby']")
	private WebElement babyOption;
	
	@FindBy(xpath="//h1[text()='Sustainable gifts for baby']")
	private WebElement veryfyGifts;
	
	
	
	public WebElement getGiftsLink() {
		return giftsLink;
	}

	public WebElement getBabyOption() {
		return babyOption;
	}

	public WebElement getVeryfyGifts() {
		return veryfyGifts;
	}
	
	
	
	
	
	

}
