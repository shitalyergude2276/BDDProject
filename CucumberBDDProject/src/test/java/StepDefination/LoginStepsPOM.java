package StepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LoginPage;

public class LoginStepsPOM {

	static WebDriver driver;
	LoginPage loginPage;
	
	@Given("User is on the login page")
	public void user_is_on_the_login_page() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.saucedemo.com/v1/");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	    loginPage = new LoginPage(driver);    
	}

	@When("User enter the valid {string} and {string}")
	public void user_enter_the_valid_username_and_password(String username, String password) {
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
	}

	@And("Clicks on login button")
	public void clicks_on_login_button() {
        loginPage.clickLogin();
	}

	@Then("User should be able to login and should navigate to home page")
	public void user_should_be_able_to_login_and_should_navigate_to_home_page() {
	 loginPage.isLogoDisplayed();
	}

}
