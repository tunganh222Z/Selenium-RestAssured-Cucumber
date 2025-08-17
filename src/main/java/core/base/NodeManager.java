package core.base;

import org.openqa.selenium.WebDriver;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public class NodeManager {
    public static WebDriver driver;
    public NodeManager (WebDriver driver){
        this.driver = driver;
    }

    private static Map<Class<?>, Object> instanceNode = new HashMap<>();

    /**
     * @param claszz
     * @return class with constructor WebDriver.class
     */
    public static <T> T getInstance(Class<T> claszz) {
        if (!instanceNode.containsKey(claszz)) {
            try {
                Constructor<T> cons = claszz.getConstructor(WebDriver.class);
                T page = cons.newInstance(driver);
                instanceNode.put(claszz, page);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return (T) instanceNode.get(claszz);
    }

}
