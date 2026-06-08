package Test;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base.BaseHome5;
import Page.Collection;

public class Collection_test extends BaseHome5{
	@Test()
	public void Collections()
	{
		Collection ob= new Collection(d);
		ob.value();
		
		
	}
}
