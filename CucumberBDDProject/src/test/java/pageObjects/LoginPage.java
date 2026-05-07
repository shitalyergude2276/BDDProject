package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage
{
  WebDriver driver;
  
  public LoginPage(WebDriver driver) {
	    this.driver = driver;
	    PageFactory.initElements(driver, this);
	}
 
 @FindBy(id="user-name")
 private WebElement txt_Username;
 
 @FindBy(id="password")
 private WebElement txt_Password;
 
 @FindBy(id="login-button")
 private WebElement btn_Login;
 
 @FindBy(xpath="//div[@class='app_logo']")
 private WebElement app_Logo;
 
 public void enterUsername(String username) {
	 txt_Username.clear();
	 txt_Username.sendKeys(username);
 }

 public void enterPassword(String password) {
	 txt_Password.clear();
     txt_Password.sendKeys(password);
 }

 public void clickLogin() {
	 btn_Login.click();
 }
 
 public boolean isLogoDisplayed() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(app_Logo));
	    return app_Logo.isDisplayed();
	}
 
  

 public void userLogin(String username , String password)
 {
	 txt_Password.sendKeys(username);
     txt_Password.sendKeys(password);
	 btn_Login.click();

 }
 
}
