package automation_exercise.ui.flow;

import automation_exercise.ui.pageManager.PageGenarator;
import automation_exercise.ui.pageManager.pages.HomePage;
import automation_exercise.ui.pageManager.pages.LoginPage;
import org.openqa.selenium.WebDriver;

public class LoginFlow {
    HomePage homePage;
    LoginPage loginPage;
    public LoginFlow () {
        homePage = PageGenarator.getHomePage();
        loginPage = PageGenarator.getLoginPage();
    }
    public void loginBy (){
        homePage.clickToSignUpLogin();
    }

}
