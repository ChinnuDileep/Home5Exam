package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseHome5;
import Page.Home;

public class Home_test extends BaseHome5{
	@Test()
	public void home()
	{
		Home ob=new Home(d);
		ob.value();
		String actitle=ob.title();
		System.out.println(actitle);
		Assert.assertEquals(actitle,"Account – House of EM5");
		String cur_url=ob.Url();
		System.out.println(cur_url);
		Assert.assertEquals(cur_url,"https://www.houseofem5.com/account?analytics_trace_id=d87386c7-8e05-4a25-bd21-231e97030014");
	}
	
	
	

}
