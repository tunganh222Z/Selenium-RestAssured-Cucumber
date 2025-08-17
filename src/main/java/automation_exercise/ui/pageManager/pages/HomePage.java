package automation_exercise.ui.pageManager.pages;

import automation_exercise.ui.base.BaseClass;
import automation_exercise.ui.components.HomePageElements;
import automation_exercise.ui.pageManager.PageGenarator;
import core.actionsBase.ui.ActionUI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BaseClass {
    ActionUI actionUI;
    public HomePage(){
        actionUI = PageGenarator.getBaseClass().actionUI;
    }

    public void clickHomePage(){
        actionUI.helloWorld();
        actionUI.clickToElement(HomePageElements.TEST_ELEMENT);
    }

    public void clickToSignUpLogin(){
        actionUI.clickToElement(HomePageElements.SIGN_UP_LOG_IN_BTN);
    }


}
