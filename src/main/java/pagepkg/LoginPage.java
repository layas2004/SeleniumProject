package pagepkg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
public WebDriver driver;

	

	@FindBy(xpath="/html/body/div[2]/div/div/div[2]/div[2]/div/div[2]")
	WebElement AccountBtn;

	@FindBy(xpath="/html/body/div[2]/div/div/div[2]/div[2]/div/div[2]/ul/li[1]/a") 
	WebElement LogIn;

	@FindBy(xpath="//*[@id=\"login_email\"]") 
	WebElement UserName;

	@FindBy(xpath="//*[@id=\"login_password\"]") 
	WebElement Pass;

	@FindBy(xpath="//*[@id=\"login_remember\"]") 
	WebElement RemMe;

	@FindBy(xpath="//*[@id=\"login_btn\"]") 
	WebElement LogInBtn;
	
	@FindBy(xpath="/html/body/div[2]/div/div/div[3]/div/div/div/ul/li[1]/a")
	  WebElement HomeLink;

	public LoginPage(WebDriver driver)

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
	
         public void LoginClick()

	{

	LogIn.click();

	}

	public void LoginSetValues(String Uname,String Pswd)

	{
		UserName.sendKeys(Uname);
		Pass.sendKeys(Pswd);		

	}

	public void LoginClk()

	{
		RemMe.click();
		LogInBtn.click();
		HomeLink.click();

	}

	

}