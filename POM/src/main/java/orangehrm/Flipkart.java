package orangehrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Flipkart {
/*WebDriver driver;
	
	public void Flipkart(WebDriver driver)//constructor
	{
		this.driver=driver;
	}*/
	
	public static void open(WebDriver driver)
	{
		driver.get("https://www.flipkart.com/");
	}
	
	public static void searchForProduct(WebDriver driver)
	{
		driver.findElement(By.name("q")).sendKeys("laptops");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		System.out.println("success");
	}


}
