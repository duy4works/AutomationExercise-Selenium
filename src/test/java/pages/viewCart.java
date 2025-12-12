package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class viewCart extends base{


    public viewCart(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    By viewCartBtn = By.cssSelector("a[href='/view_cart']");

   public void verifyViewCartPage(){

       driver.findElement(viewCartBtn).click();
       String actualUrl = driver.getCurrentUrl();
       Assert.assertEquals(actualUrl, "https://automationexercise.com/view_cart","Error: Wrong Url!");

   }
   public void verifyCartQuantity(int expectedQuantity){
       List<WebElement> productList = driver.findElements(By.cssSelector("#cart_info tbody tr"));
       System.out.println("The total product in view cart page: " + productList.size());
       int actualQuantity = productList.size();
       Assert.assertEquals(actualQuantity, expectedQuantity,"Error: The quantity of products in view cart are not suit with actual number!");
   }





}
