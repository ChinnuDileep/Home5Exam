package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Collection {
	
	@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a/img")
	WebElement firstdisplay;
	@FindBy(xpath="//*[@id=\"relatedProducts\"]/div/div[2]/div/div/div[1]/div/div[11]/div/div/div/div[1]")
	WebElement featuredpro;
	@FindBy(xpath="	//*[@id=\"relatedProducts\"]/div/div[2]/div/div/div[1]/div/div[11]/div/div/div/div[1]/div[2]/div")
	WebElement sele;
	@FindBy(name="add")
	WebElement cart;
	WebDriver d;

	public Collection(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);	}

	public void value()
	{
		
		WebElement elementToHover = d.findElement(By.xpath("//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span"));
		Actions a = new Actions(d);
		a.moveToElement(elementToHover).perform();
		firstdisplay.click();
		WebElement sortByDropdown = d.findElement(By.xpath("//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]"));
Select select = new Select(sortByDropdown);
		select.selectByIndex(2);
		featuredpro.click();
		sele.click();
		cart.click();
		 
		
	}
	
	

}
