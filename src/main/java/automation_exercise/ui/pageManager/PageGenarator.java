package automation_exercise.ui.pageManager;

import automation_exercise.ui.base.BaseClass;
import automation_exercise.ui.pageManager.pages.HomePage;
import automation_exercise.ui.pageManager.pages.LoginPage;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public class PageGenarator {
    private static Map<Class<?>, Object> cachePage = new HashMap<>();
    public static BaseClass getBaseClass(){
        return getPage(BaseClass.class);
    }

    public static HomePage getHomePage(){
        return getPage(HomePage.class);
    }

    public static LoginPage getLoginPage(){
        return getPage(LoginPage.class);
    }

    private static <T> T getPage(Class<T> clazz) {
        Object classT = cachePage.get(clazz);
        if (classT == null) {
            try {
                Constructor<T> constructor = clazz.getDeclaredConstructor();
                T newInstance = constructor.newInstance();
                cachePage.put(clazz, newInstance);
                return newInstance;
            } catch (Exception e ){
                e.printStackTrace();
            }
        }
        return clazz.cast(classT);
    }
}
