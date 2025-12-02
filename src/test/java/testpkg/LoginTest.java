package testpkg;
import org.testng.annotations.Test;
import basepkg.BaseClass;
public class LoginTest extends BaseClass

{

	@Test

     public void LoginFn()

	{
        Log.AccountMouseHover();
        Log.LoginClick();
        Log.LoginSetValues("anu", "anu1234");
        Log.LoginClk();

	}

}