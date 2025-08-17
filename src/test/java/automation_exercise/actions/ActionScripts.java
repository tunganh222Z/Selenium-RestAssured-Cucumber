package automation_exercise.actions;

import automation_exercise.ui.flow.LoginFlow;
import core.actionsBase.ui.ActionUI;
import core.base.NodeManager;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class ActionScripts {
    LoginFlow loginFlow = new LoginFlow();
    public ActionScripts() {

    }

    public void openURL() {
        NodeManager.getInstance(ActionUI.class).openURL("https://automationexercise.com/");
    }

    public void clickTovkl() {
        loginFlow.loginBy();
    }
}
