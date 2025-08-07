package test_page_object_modal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import orangehrm.Amezonopen;
import orangehrm.Flipkart;

public class Testpom {
		public static void main(String[] args) {
			WebDriver driver=new ChromeDriver();
			Amezonopen.open(driver);
			Amezonopen.searchForProduct(driver);
			Flipkart.open(driver);
			Flipkart.searchForProduct(driver);
			
			
			
			

		
	}
	

}
