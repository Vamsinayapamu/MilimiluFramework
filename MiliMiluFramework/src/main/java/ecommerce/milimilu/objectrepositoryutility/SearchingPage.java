package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchingPage {
	
	WebDriver driver;
	public SearchingPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='search_input']")
	private WebElement searchBar;
	
	@FindBy(xpath="//p[text()='Organic cotton men T-shirt with Lemon']")
	private WebElement selectTshirt;
	
	@FindBy(xpath="//div[@class='radios--container']/label[@data-text='L']")
	private WebElement sizeOfTshirt;
	
	public WebElement getSearchBar() {
		return searchBar;
	}

	public WebElement getSelectTshirt() {
		return selectTshirt;
	}

	public WebElement getSizeOfTshirt() {
		return sizeOfTshirt;
	}
	
	public void selectOneTshirt(String name)
	{
		searchBar.sendKeys(name, Keys.ENTER);
		selectTshirt.click();
		sizeOfTshirt.click();
	}

}
