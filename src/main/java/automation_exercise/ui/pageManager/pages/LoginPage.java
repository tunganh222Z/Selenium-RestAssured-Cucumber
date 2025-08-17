package automation_exercise.ui.pageManager.pages;

import automation_exercise.ui.base.BaseClass;
import automation_exercise.ui.pageManager.PageGenarator;
import core.actionsBase.ui.ActionUI;

public class LoginPage{
    ActionUI actionUI;
    public LoginPage(){
        actionUI = PageGenarator.getBaseClass().actionUI;
    }
    public void testcall(){
        actionUI.clickToElement("TEST");
    }
}
