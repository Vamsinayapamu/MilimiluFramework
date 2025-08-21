package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BoysPage {
	
	WebDriver driver;
	public BoysPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Boys']")
	private WebElement boysLink;
	
	@FindBy(xpath="//div[@id='x-menu_boys']/descendant::a[text()='Shirts & Tops']")
	private WebElement clickOnShitsTopsBtn;
	
	@FindBy(xpath="//p[text()='Kids Bamboo vanilla T-shirt - There is no planet B']")
	private WebElement selectBoyProduct;
	
	@FindBy(xpath="//div[@class='radios--container']/label[@data-text='8-10 years']")
	private WebElement sizeBtn;
	
	@FindBy(xpath="//button[@class='layout--close']")
	private WebElement closeBtn;
	
	public WebElement getcloseBtn() {
		return closeBtn;
	}
	
	
	public WebElement getBoysLink() {
		return boysLink;
	}

	public WebElement getClickOnShitsTopsBtn() {
		return clickOnShitsTopsBtn;
	}

	public WebElement getSelectBoyProduct() {
		return selectBoyProduct;
	}

	public WebElement getSizeBtn() {
		return sizeBtn;
	}
	
	

}
