package StepDefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.TestContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginStepDefs {
    WebDriver  driver;


    public LoginStepDefs(TestContext context) {
        this.driver = context.getDriver();
    }

    @Given("User navigates to {string}")
    public void user_navigates_to(String string) {
         //driver=new ChromeDriver();
        driver.get(string);

    }
    @When("User enter {string}")
    public void user_enter(String string) {
        String text=driver.getTitle();
        System.out.println(text);

    }
    @Then("Check options get dispaly")
    public void check_options_get_dispaly() {
        driver.quit();
    }

}
