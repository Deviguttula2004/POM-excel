package pom_pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;


public class loginpage {
	private WebDriver driver;
	
	private final String url ="https://www.saucedemo.com/";
	
	//locator
	private By usernamefield = By.id("user-name");
	private By passwordfield = By.id("password");
	private By loginbutton = By.id("login-button");
	//construtor
	public loginpage(WebDriver driver) {
		this.driver=driver;
		}
	
		// navigate to login page
		public void navigateto() {
		if(!driver.getCurrentUrl().equals(url)) {
			driver.get(url);
			
		}}
		public void login(String username, String password) {
			driver.findElement(usernamefield).sendKeys(username);
			driver.findElement(passwordfield).sendKeys(password);
			driver.findElement(loginbutton).click();
		}
	}
	


