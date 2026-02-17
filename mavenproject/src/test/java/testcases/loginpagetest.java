package testcases;

import pom_pages.loginpage;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class loginpagetest {
	public static void main(String[] args) {
		WebDriver driver;
		loginpage loginpage;

		driver = new ChromeDriver();
		loginpage = new loginpage(driver);

		loginpage.navigateto();
		loginpage.login("standard_user", "secret_sauce");

//loginpage.navigateTo();
//loginpage.page("invalid_user","wrong_password");

//driver.quit();

	}
}
