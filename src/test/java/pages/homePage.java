package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class homePage {

    WebDriver driver;

    By subscriptionHeader = By.xpath("//h2[contains(text(),'Subscription')]");
    By emailInput = By.id("susbscribe_email");
    By subscribeBtn = By.id("subscribe");
    By successfulMess = By.xpath("//*[contains(text(),'You have been successfully subscribed!')]");

    public homePage(WebDriver driver){
        this.driver = driver;
    }

    public void verifySubscription(String email){

        WebElement header = driver.findElement(subscriptionHeader);
        String actualHeader = header.getText();
        Assert.assertEquals(actualHeader, "SUBSCRIPTION","Error: The header is not displayed exactly!");
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(subscribeBtn).click();
        WebElement message = driver.findElement(successfulMess);
        String actualMess = message.getText();
        Assert.assertEquals(actualMess,"You have been successfully subscribed!", "Error: The message is not dispayed exactly!");

    }

}
