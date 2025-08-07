package BASE_OBJECT_MODAL.baseobjectmodal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

//public class Flipcartopen {
	WebDriver driver;
	public Flipcartopen(WebDriver driver)
	{
		this.driver=driver;
	}
	public void open()
	{
		driver.get("www.flipcart.com");
		
		
	}
	public void searchbox(String productname)
	{
		WebElement searchbox=driver.findElement(By.name("q"));
		searchbox.sendKeys(productname);
		WebElement button=driver.findElement(By.xpath("//button[@type='submit']"));
		button.click();
		System.out.println("success");
	}
	
	


}
