package stepDefinition;

import Page.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static Actions.Action.navigate;
import static Actions.Action.sendKey;
import static stepDefinition.AbstractStepDef.driver;
import static stepDefinition.AbstractStepDef.loginPageUrl;

public class LoginFunctionality {
    @Given("login insert username")
    public void InsertUsername() throws InterruptedException {
        navigate(loginPageUrl, driver);
        wait(3);
        sendKey(LoginPage.getUsernameField(), "Elena");

    }
    @And("user insert password")
    public void InsertPassword() throws InterruptedException {
        sendKey(loginPage.getPasswordField(), "admin");
    }
    @When("user clicks on Login button")
    public void clickOnLoginButton() {
    }
    @Then("user is redirected to homepage")
    public void redirectToHomepage() {
    }
    @And("user clicks on LogOut button")
    public void userclicksOnLogOutButton() {
    }
    @And("insert username")
    public void insertValidUsername() {
    }
    @And("insert password")
    public void insertValidPassword() {}
}

