package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	WebDriver d;
	@FindBy(xpath="//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebElement login;
	@FindBy(id="CustomerEmail")
	WebElement email;
	@FindBy(id="CustomerPassword")
	WebElement pass;
	@FindBy(xpath="//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement button;
	 public Home(WebDriver d) {
			this.d=d;
			PageFactory.initElements(d,this);
		}
	 public void value()
	 {
		 login.click();
		 email.sendKeys("Demouserbot07@gmail.com");
		 pass.sendKeys("123123");
		 button.click();
	 }
	 public String title()
		{
			return d.getTitle();
		}
	 public String Url()
		{
			return d.getCurrentUrl();
		}
}
