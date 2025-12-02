package testpkg;
import org.testng.annotations.Test;



import basepkg.BaseClass;



public class SearchTest extends BaseClass

{

	@Test

	public void SearcFn()

	{

		Search.SearchProd("Kitchen Set");

	}

}