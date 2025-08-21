package ecommerce.milimilu.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DesignersPage {

	WebDriver driver;
	public DesignersPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Designers']")
	private WebElement designerLink;
	
	@FindBy(xpath="(//a[text()='MiliMilu'])[2]")
	private WebElement milimiluBtn;
	
	@FindBy(xpath="//p[text()='Kids Bamboo Black T-shirt - There is no planet B']")
	private WebElement selectOneMiliniluProduct;
	
	@FindBy(xpath="//h2[text()='Kids Bamboo Black T-shirt - There is no planet B']")
	private WebElement fetchmilimiluProductName;
	
	public WebElement getDesignerLink() {
		return designerLink;
	}

	public WebElement getMilimiluBtn() {
		return milimiluBtn;
	}

	public WebElement getSelectOneMiliniluProduct() {
		return selectOneMiliniluProduct;
	}

	public WebElement getfetchmilimiluProductName() {
		return fetchmilimiluProductName;
	}
	
	
	
	
	
	
	
	
	
	
	
}
