package windowshandle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class switchto {
	public static void main(String[]args) throws InterruptedException{
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.google.com");
	driver.manage().window().maximize();
	
	String window= driver.getWindowHandle();
	 driver.switchTo().newWindow(WindowType.TAB);
	 driver.get("https://www.google.com/imghp?hl=en&ogbl");
	 System.out.println(driver.getWindowHandles().size());
	 driver.switchTo().window(window);
	 Thread.sleep(5000);
	 driver.close();
	 System.out.println(driver.getWindowHandles().size());
	 driver.quit();

}}
