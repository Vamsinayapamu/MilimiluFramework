package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MilimiluHomePage {
	
	WebDriver driver;
	public MilimiluHomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Women']")
	private WebElement womenLink;
	
	@FindBy(xpath="(//*[local-name()='svg' and @class='icon--root icon--chevron-down'])[2]")
	private WebElement currencyBtn;
	
	@FindBy(xpath="//span[text()='Girls']")
	private WebElement girlsLink;
	
	@FindBy(xpath="//span[text()='Boys']")
	private WebElement boysLink;
	
	@FindBy(xpath="//span[text()='Baby']")
	private WebElement babyLink;
	
	@FindBy(xpath="//span[text()='Men']")
	private WebElement menLink;
	
	@FindBy(xpath="//span[text()='Gifts']")
	private WebElement giftsLink;
	
	@FindBy(xpath="//span[text()='Designers']")
	private WebElement disignersLink;
	
	@FindBy(xpath="//span[text()='Blog']")
	private WebElement blogLink;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getWomenLink() {
		return womenLink;
	}

	public WebElement getCurrencyBtn() {
		return currencyBtn;
	}

	public WebElement getGirlsLink() {
		return girlsLink;
	}

	public WebElement getBoysLink() {
		return boysLink;
	}

	public WebElement getBabyLink() {
		return babyLink;
	}

	public WebElement getMenLink() {
		return menLink;
	}

	public WebElement getGiftsLink() {
		return giftsLink;
	}

	public WebElement getDisignersLink() {
		return disignersLink;
	}

	public WebElement getBlogLink() {
		return blogLink;
	}
	
	
	
	
	
}
