package automation_exercise.ui.base;

import automation_exercise.ui.flow.LoginFlow;
import core.actionsBase.ui.ActionUI;
import core.base.NodeManager;
import org.openqa.selenium.WebDriver;

public class BaseClass {
    public final ActionUI actionUI;
    public BaseClass(){
        actionUI = NodeManager.getInstance(ActionUI.class);
    }

    public ActionUI getActionsUI() {
        return this.actionUI;
    }
}
