package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//ul[@id='toolbar--region-countryselector']/descendant::span[@data-country=\\\"Australia\\\"]")
	private WebElement countryOprtionsBtn;
	
	@FindBy(xpath="(//button[@class='disclosure--toggle'])[2]")
	private WebElement countryBtn;
	
	@FindBy(xpath="//*[local-name()='svg' and @class='needsclick  kl-private-reset-css-Xuajs1']")
	private WebElement handlePopup;
	
	@FindBy(xpath="//nav[@class='header--secondary-nav']/button")
	private WebElement searchBtn;
	
	public WebElement getSearchBtn() {
		return searchBtn;
	}
	
	public WebElement gethandlePopup() {
		return handlePopup;
	}
	
	public WebElement getcountryBtn() {
		return countryBtn;
	}
	
	public WebElement getcountryOprtionsBtn() {
		return countryOprtionsBtn;
	}
	

}
