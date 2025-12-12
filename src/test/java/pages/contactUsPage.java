package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class contactUsPage {
    WebDriver driver;

    public contactUsPage(WebDriver driver){
        this.driver = driver;
    }

    By bthContactUs = By.xpath("//*[contains(text(), 'Contact us')]");
    By headerContactUs = By.xpath("//h2[contains(text(),'Get In Touch')]");

    By nameInput = By.cssSelector("[data-qa='name']");
    By emailInput = By.cssSelector("[data-qa='email']");
    By subjectInput = By.cssSelector("[data-qa='subject']");
    By messageInput = By.id("message");
    By submitBtn = By.cssSelector("[data-qa='submit-button']");
    public void verifyContactUsPage(){

        driver.findElement(bthContactUs).click();
        WebElement header = driver.findElement(headerContactUs);
        Assert.assertTrue(header.isDisplayed(),"Error: Can not find the header of the page");

    }

    public void verifySubmitForm(String name,String email,String subject,String message){

        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(subjectInput).sendKeys(subject);
        driver.findElement(messageInput).sendKeys(message);
        driver.findElement(submitBtn).click();
        //to cancel/dismiss the alert:
        //driver.switchTo().alert().dismiss();

        driver.switchTo().alert().accept();


    }

}
