package pagepkg;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;



public class SearchPage 

{

	public WebDriver driver;

	

	@FindBy(xpath="//*[@id=\"product_search_form\"]/div/input")

	WebElement Searchbar;

	

	

	@FindBy(xpath="//*[@id=\"product_search_form\"]/div/div/button/i")

	WebElement SearchBtn;

	

	@FindBy(xpath="//*[@id=\"shop\"]/div/div/div[1]/div[2]/div[3]/div/div[2]/div/button")

	WebElement AddToCart;

	

	public SearchPage(WebDriver driver)

	{

		this.driver=driver;

		PageFactory.initElements(driver, this);

	}

	

	public void SearchProd(String name)

	{

		Searchbar.sendKeys(name);

		SearchBtn.click();

		AddToCart.click();

		

	}

}