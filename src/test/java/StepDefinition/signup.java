package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class signup {

	 WebDriver driver;

	    @Given("Launching Browser")
	    public void launching_browser() {
	       // WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	      //  driver.get("https://www.facebook.com/r.php?entry_point=login");
	        System.out.println("Browser launched successfully");
	    }

	    @When("Entering First Name {string}")
	    public void entering_first_name(String username) {
	        System.out.println("Entering First Name: " + username);
	        driver.findElement(By.name("firstname")).sendKeys(username);
	    }

	    @When("Last Name {string}")
	    public void last_name(String lastname) {
	        System.out.println("Entering Last Name: " + lastname);
	        driver.findElement(By.name("lastname")).sendKeys(lastname);
	    }

	    @When("Other details")
	    public void other_details() {
	        System.out.println("Entering other details...");
	        // Add more fields here if needed
	    }

	    @Then("Click on SignIn Button")
	    public void click_on_sign_in_button() {
	        System.out.println("Clicking on SignIn Button");
	        driver.findElement(By.name("websubmit")).click();

	        driver.quit();  // Close browser
	    }


}
