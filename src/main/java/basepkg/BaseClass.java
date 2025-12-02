package basepkg;

import java.lang.reflect.Method;

import java.time.Duration;



import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterTest;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.BeforeTest;



import pagepkg.CartPage;

import pagepkg.LogOutPage;

import pagepkg.LoginPage;

import pagepkg.RegisterPage;

import pagepkg.SearchPage;



public class BaseClass 

{

	public static WebDriver driver;

	

	public LoginPage Log;

	public RegisterPage Reg;

	public LogOutPage LogOt;

	public SearchPage Search;

	public CartPage Cart;

	

	@BeforeTest

	public void SetUp()

	{

		driver=new ChromeDriver();

		driver.get("https://winmagictoys.com/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

	}

	

	@BeforeMethod

	public void mthd(Method method)

	{		

		Log=new LoginPage(driver);

		Reg=new RegisterPage(driver);

		LogOt=new LogOutPage(driver);

		Search=new SearchPage(driver);

		Cart=new CartPage(driver);

	}

    @AfterTest

	public void TearDown()

	{

	driver.quit();

	}
}