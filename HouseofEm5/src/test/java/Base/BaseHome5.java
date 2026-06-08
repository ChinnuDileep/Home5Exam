package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseHome5 {
	 protected WebDriver d;
	@BeforeTest()
	public void load()
	{
		
		d=new ChromeDriver();
		d.get("https://www.houseofem5.com/");
		d.manage().window().maximize();
	}
	@AfterTest()
	public void close()
	{
		d.quit();
	}

}
