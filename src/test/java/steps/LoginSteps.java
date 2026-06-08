package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import utils.CommonMethods;
import utils.ConfigReader;

public class LoginSteps extends CommonMethods {
    @When("the username field is empty")
    public void theUsernameFieldIsEmpty() {
       loginPage.usernameField.clear();

    }

    @And("user clicks on login button")
    public void userClicksOnLoginButton() {
        click(loginPage.loginButton);
    }

    @Then("the username error message {string} should be displayed")
    public void theUsernameErrorMessageShouldBeDisplayed(String arg0) {
        Assert.assertEquals(arg0,loginPage.usernameError.getText());
    }

    @When("the password field is empty")
    public void thePasswordFieldIsEmpty() {

        loginPage.passwordField.clear();
    }

    @Then("the password error  message {string} should be displayed")
    public void thePasswordErrorMessageShouldBeDisplayed(String arg0) {
        Assert.assertEquals(arg0,loginPage.passwordError.getText());
    }

    @When("user enters invalid username or password")
    public void userEntersInvalidUsernameOrPassword() {
        sendText("jksei0", loginPage.usernameField);
        sendText("lloowsd", loginPage.passwordField);
    }

    @Then("the error message  {string} should be displayed")
    public void theErrorMessageShouldBeDisplayed(String arg0) {
        Assert.assertEquals(arg0,loginPage.invalidCredential.getText());
    }

    @And("user write the correct credential")
    public void userWriteTheCorrectCredential() {
        initializePageObjects();
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);
    }

    @And("user clicks on the login button")
    public void userClicksOnTheLoginButton() {
        click(loginPage.loginButton);
    }

    @Then("user should be logged in")
    public void userShouldBeLoggedIn() {
        Assert.assertTrue(loginPage.dashboardText.isDisplayed());
    }
}
