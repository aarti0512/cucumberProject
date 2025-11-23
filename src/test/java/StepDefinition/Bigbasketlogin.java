package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class Bigbasketlogin {
	
	@Given("Browser Launching")
	public void launchingBrowser(){
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.bigbasket.com/");
	}
	
	@When("Entering valid Mobile number")
	public void entering_valid_mobile_number() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}

	@When("User click on continueButton")
	public void user_click_on_continue_button() {

	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@Then("OTP page should be displayed")
	public void otp_page_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@When("Entering invalid Mobile number")
	public void entering_invalid_mobile_number() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}

	@Then("Error message should be displayed")
	public void error_message_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}



}
