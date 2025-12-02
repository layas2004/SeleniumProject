package pagepkg;



import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;



public class LogOutPage 

{

public WebDriver driver;

	

	@FindBy(xpath="/html/body/div[2]/div/div/div[2]/div[2]/div/div[2]")

	WebElement AccountBtn;

	

	@FindBy(xpath="/html/body/div[2]/div/div/div[2]/div[2]/div/div[2]/ul/li[8]/a")

	WebElement LogOutLink;

	

	public LogOutPage(WebDriver driver)

	{

		this.driver=driver;

		PageFactory.initElements(driver, this);

	}

	

	

	public void AccountMouseHover()

	{

		System.out.println("Mouse Hover starting");

		WebElement mouseHov=AccountBtn;

	

		Actions act=new Actions(driver);

		act.moveToElement(mouseHov).build().perform();

	}

	

	public void LogOutClick()

	{

		LogOutLink.click();

	}

}