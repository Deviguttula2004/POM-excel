package pom_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;

public class pagefactory {
private WebDriver driver;
	
	private final String url ="https://www.saucedemo.com/";
	// web elements
	@FindBy(id ="user-name")
	private WebElement usernameField ;
	@FindBy(id ="password")
	private WebElement passwordField ;
	@FindBy(id ="login-button")
	private WebElement loginbutton ;
	@FindBy(css ="h3[data-test-error]")
	private WebElement errormessage;
	
	//construtor
	public pagefactory(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
}
