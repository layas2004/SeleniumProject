package testpkg;
import org.testng.annotations.Test;
import basepkg.BaseClass;
public class RegisterTest extends BaseClass

{
     @Test
     public void RegisterTest() 

	{

		Reg.AccountMouseHover();
		Reg.RegisterClick();
		Reg.setValues("anu dev", "anu123", "anu@gmail.com", "Kottayam", "anu1234", "anu1234");
		Reg.RegisterBtnClick();

	}
}