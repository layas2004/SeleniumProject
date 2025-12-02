package pagepkg;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

   public class RegisterPage {
    public WebDriver driver;

	@FindBy(xpath="/html/body/div[2]/div/div/div[2]/div[2]/div/div[2]")
	WebElement AccountBtn;

	@FindBy(xpath="/html/body/div[2]/div/div/div[2]/div[2]/div/div[2]/ul/li[2]/a")
	WebElement Register;

	@FindBy(xpath="//*[@id=\"address_amaila\"]")
	WebElement FirstName;

	@FindBy(xpath="//*[@id=\"l-name\"]")
	WebElement UserName;

	@FindBy(xpath="//*[@id=\"address_amailaw\"]")
	WebElement EmailID;

	@FindBy(xpath="//*[@id=\"address_city\"]")
	WebElement City;

	@FindBy(xpath="//*[@id=\"exampleInputPassword16\"]")
	WebElement Pswd;

	@FindBy(xpath="//*[@id=\"exampleInputPassword15\"]")
	WebElement ConfirmPswd;

	@FindBy(xpath="//*[@id=\"profile\"]/form/div[2]/input")
	WebElement RegisterBtn;

	@FindBy(xpath="//*[@id=\"Check11\"]")
	WebElement ChkBox;

	public RegisterPage(WebDriver driver)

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
           public void RegisterClick()
	 {

		Register.click();		

	}

	public void setValues(String FName,String UName,String Email,String CityName,String pass,String ConfirmPass)

	{
        FirstName.sendKeys(FName);
        UserName.sendKeys(UName);
        EmailID.sendKeys(Email);
        City.sendKeys(CityName);
        Pswd.sendKeys(pass);
        ConfirmPswd.sendKeys(ConfirmPass);

	}
	    public void RegisterBtnClick()

	{
        ChkBox.click();
        RegisterBtn.click();
     
	}



}

