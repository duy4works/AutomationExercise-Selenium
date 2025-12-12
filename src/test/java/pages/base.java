package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class base {

    WebDriver driver;

    public base(WebDriver driver){
        this.driver = driver;
    }

    public void hoverElement(WebElement element){
        try{
            Actions actions = new Actions(driver);
            actions.moveToElement(element).perform();
            System.out.println("Hovered to element");
        }catch (Exception e){
            System.out.println("Error when hovering "+ e.getMessage());
        }
    }

}
