package orangehrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Amezonopen {
//WebDriver driver;
	
	/*public void Amezonopen(WebDriver driver)//constructor
	{
		this.driver=driver;
	}*/
	
	public static void open(WebDriver driver)
	{
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=767035064135&hvpos=&hvnetw=g&hvrand=12794359590587620611&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9148884&hvtargid=kwd-64107830&hydadcr=14452_2425617&gad_source=1");
	}
	
	public static void searchForProduct(WebDriver driver)
	{
driver.findElement(By.id("twotabsearchtextbox")).sendKeys("phones");
		driver.findElement(By.id("nav-search-submit-button")).click();
		System.out.println("amazon Executed Successfully");
		
	}


}
