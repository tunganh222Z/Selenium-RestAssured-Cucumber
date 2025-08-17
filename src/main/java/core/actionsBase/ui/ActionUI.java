package core.actionsBase.ui;


import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

@Log4j2
public class ActionUI {
    WebDriver driver;
    public ActionUI(WebDriver driver) {
        this.driver = driver;
    }
    public void helloWorld (){
        System.out.println("call from ActionUI");
    }

    private WebElement findElement(String element){
        return driver.findElement(By.xpath(element));
    }

    public void openURL(String url){
        driver.get(url);
        log.info("OPEN URL : ----> {}", url);
    }

    public void clickToElement(String element) {
        findElement(element).click();
        System.out.println(driver != null ? "driver not null" : "driver null vkl");
        log.info("CLICK TO ELEMENT : ----> {}", element);
    }

    public boolean waitElement (String element){
        boolean res = true;
        log.info("WAIT ELEMENT {} BY CONDITION {}", res ? "SUCCESS" : "FALSE", "CONDITION TEST");
        return false;
    }
}
