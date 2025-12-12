package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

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
   public void verifyCartAfterAddProduct(){

   }





}
