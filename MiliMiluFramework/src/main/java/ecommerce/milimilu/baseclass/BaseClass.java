package ecommerce.milimilu.baseclass;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import ecommerce.milimilu.generic.databaseutility.DataBaseUtility;
import ecommerce.milimilu.generic.fileutility.ExcelUtility;
import ecommerce.milimilu.generic.fileutility.FileUtility;
import ecommerce.milimilu.objectrepositoryutility.WomenPage;
//import ecommerce.milimilu.objectrepositoryutility.HomePage;
//import ecommerce.milimilu.objectrepositoryutility.LoginPage;
import ecommerce.milimilu.webdriverutility.JavaUtility;
import ecommerce.milimilu.webdriverutility.UtilityClassObject;
import ecommerce.milimilu.webdriverutility.WebDriverUtility;

public class BaseClass {
	
	//create objects
	public DataBaseUtility dbLib=new DataBaseUtility();
	public FileUtility fLib=new FileUtility();
	public  ExcelUtility eLib=new ExcelUtility();
	public JavaUtility jLib=new JavaUtility();
	public WebDriverUtility wLib=new WebDriverUtility();
	
	
	public WebDriver driver;
	public static WebDriver sdriver;
	
	@BeforeSuite(groups = {"SmokeTest" , "RegressionTest"})
	public void configBS() throws SQLException {
		System.out.println("==Connect to DB , Reort config==");
		dbLib.getDbconnection();
	}
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = {"SmokeTest" , "RegressionTest"})
//	public void configBC(@Optional() String broswer) throws Throwable {
		public void configBC() throws Throwable {
		System.out.println("==Lunch the Browser==");
//		String BROWSER= broswer;
		String BROWSER= fLib.getDataFromPropertiesFile("browser");

		if(BROWSER.contains("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(BROWSER.contains("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(BROWSER.contains("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new ChromeDriver();
		}
		sdriver=driver;
		UtilityClassObject.setDriver(driver);
		
		
	}
	@BeforeMethod(groups = {"SmokeTest" , "RegressionTest"})
	public void configBM() throws Throwable {
		System.out.println("==login==");
		driver.manage().window().maximize();
		String URL= fLib.getDataFromPropertiesFile("url");
		System.out.println("U:"+URL);
	    driver.get(URL);
		
			
	}
	@AfterMethod(groups = {"SmokeTest" , "RegressionTest"})
	public void configAM() {
		System.out.println("==logout==");
		//HomePage hp=new HomePage(driver);
		//hp.logout(driver);	
	}
	@AfterClass(groups = {"SmokeTest" , "RegressionTest"})
	public void configAC() {
		System.out.println("==close the Browser==");
		driver.quit();
		
	}
	@AfterSuite(groups = {"SmokeTest" , "RegressionTest"})
	public void configAS() throws SQLException {
		System.out.println("==close DB , Report backup ==");
		dbLib.closeDbconnection();
	}

}
