package pom_pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class googlesearchpages {
	static WebElement elem =null;
	public static WebElement textbox_search(WebDriver Driver) {
		elem= Driver.findElement(By.name("q"));
		return elem;
	}

}
