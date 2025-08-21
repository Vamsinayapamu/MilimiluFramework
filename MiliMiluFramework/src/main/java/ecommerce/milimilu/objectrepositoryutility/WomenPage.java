package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WomenPage {
	
	WebDriver driver;
	public WomenPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h1[text()='Eco friendly bags and pouches']")
	private WebElement womenText;
	
	@FindBy(xpath="//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")
	private WebElement handlePopup;
	
	@FindBy(xpath="//span[text()='Women']")
	private WebElement womenLink;
	
	@FindBy(xpath="//div[@id='x-menu_women']/div/ul//a[text()='Dresses']")
	private WebElement dressesLink;
	
	@FindBy(xpath="//p[text()='Women black linen dress - Button']")
	private WebElement productLink;
	
	@FindBy(xpath="//div[@id='x-menu_women']/descendant::a[text()='Bags']")
	private WebElement bagsLink;
	
	@FindBy(xpath="//p[text()='Crossbody bag/waist bag - Sunset']")
	private WebElement anybagProduct;
	
	public WebElement getanybagProduct() {
		return anybagProduct;
	}
	
	public WebElement getbagsLink() {
		return bagsLink;
	}
	
	public WebElement getHandlePopup() {
		return handlePopup;
	}

	public WebElement getWomenLink() {
		return womenLink;
	}

	public WebElement getDressesLink() {
		return dressesLink;
	}

	public WebElement getProductLink() {
		return productLink;
	}
	
	public WebElement getwomenText() {
		return womenText;
	}
	
	public void clickDressesBtn()
	{	
		dressesLink.click();
	}
	public void clickSpecificDress()
	{	
		anybagProduct.click();
	}
	

	
	


	
	
	
}
