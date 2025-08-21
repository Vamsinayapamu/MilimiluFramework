package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsCastPage {
	
	WebDriver driver;
	public ProductsCastPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//p[text()='Crossbody bag/waist bag - Sunset']/../../..//span[@class='product--price']")
	private WebElement beforeCost;
	
	@FindBy(xpath="//div[@class='cart--totals']/descendant::div[@class='cart--total-price money']")
	private WebElement afterCost;
	
	@FindBy(xpath="//div[@class='quantity-selector--container']/descendant::button[@class='quantity-selector--plus']")
	private WebElement increaseSimble;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getBeforeCost() {
		return beforeCost;
	}

	public WebElement getAfterCost() {
		return afterCost;
	}

	public WebElement getIncreaseSimble() {
		return increaseSimble;
	}
	
	
	

}
