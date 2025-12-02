package testpkg;
import org.testng.annotations.Test;



import basepkg.BaseClass;



public class CartTest extends BaseClass

{

	@Test

	public void CartFn()

	{

		Cart.AddToCartClick();

	}

}