package automation_exercise.steps;

import automation_exercise.actions.ActionScripts;
import core.base.NodeManager;
import io.cucumber.java.en.*;

public class steps {

    ActionScripts actions () {
        return new ActionScripts();
    }

    @And("call hello world !")
    public void testCallHelloWorld (){
        System.out.println("hello World");
    }

    @Then("call hell world {int} !!!")
    public void callHellWorld(int arg0) {
    }

    @When("Open url automationexercise.com")
    public void openUrl() {
        actions().openURL();
    }

    @Then("Navigate to SignUp Login page")
    public void clickToSignUpLoginPage() {
        actions().clickTovkl();
    }
}
