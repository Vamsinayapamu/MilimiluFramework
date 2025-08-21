package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//product-buy-buttons-element[@class='product-buy-buttons--root']/button")
	private WebElement addToCartBtn;
	
	@FindBy(xpath="//div[text()='Congratulations! You qualify for free shipping.']")
	private WebElement succesMsg;
	
	public WebElement getAddToCartBtn() {
		return addToCartBtn;
	}

	public WebElement getSuccesMsg() {
		return succesMsg;
	}
	
	public void cartDetails()
	{
		addToCartBtn.click();
		
	}
	
	
	

}
