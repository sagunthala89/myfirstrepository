package BASE_OBJECT_MODAL.baseobjectmodal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

//public class Amezonopen {
	WebDriver driver;
	public Amezonopen (WebDriver driver)
	{
		this.driver=driver;
	}
	public void open()
	{
		driver.get("www.amezon.com");
		
		
	}
	public void searchbox(String productname)
	{
		WebElement searchbox=driver.findElement(By.id("twotabsearchtextbox"));
		searchbox.sendKeys(productname);
		WebElement button=driver.findElement(By.id("nav-search-submit-button"));
		button.click();
		System.out.println("success");


}
}
