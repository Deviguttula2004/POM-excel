package testcases;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pom_pages.googlesearchpages;

public class searchpages {
	static WebDriver driver;
	public static void main(String[]args) {
		googlesearch();
		//driver.quit();
	}
public static void  googlesearch(){
	driver=new ChromeDriver();
	driver.get("https://www.google.com");
	driver.manage().window().maximize();
	
	googlesearchpages.textbox_search(driver).sendKeys("India");
	googlesearchpages.textbox_search(driver).sendKeys(Keys.ENTER);

	
}
}
