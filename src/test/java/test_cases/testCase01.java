package test_cases;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.Select;

public class testCase01 extends testBase {

    @Test
                                                                                                                       public void testRegister() throws InterruptedException {


        //2.1.verify homepage:
        String actualUrl = driver.getCurrentUrl();
        String expectedUrl = "https://automationexercise.com/";

        Assert.assertEquals(actualUrl, expectedUrl, "Erorr: current link is not right.");

        /*
        //2.2. Verify the title:
        String currentTitle = driver.getTitle();
        String expectedTitle = "Automation Exercise";

        Assert.assertEquals(currentTitle, expectedTitle,"Erorr: current url is wrong!");


        //2.3. Verify the logo alt:
        WebElement logoElement = driver.findElement(By.cssSelector("div.logo img"));

        String currentAltLogo = logoElement.getAttribute("alt");
        System.out.println("Text thực tế lấy được là: " + currentAltLogo);


        String expectedLogoAlt = "Website for automation practice";

        Assert.assertEquals(currentAltLogo, expectedLogoAlt,"Error: current url is wrong!");
        */


        //3. Click on 'Signup / Login' button:

        WebElement btnLogin = driver.findElement(By.cssSelector("a[href='/login']"));
        btnLogin.click();

        //4. Verify signup user is visible:

        //step: find header contain the text:
        WebElement header = driver.findElement(By.xpath("//h2[contains(text(),'New User Signup')]"));
        System.out.println(header.getText());


        Assert.assertTrue(header.isDisplayed(), "Error: The Sign up new user is not visible!");


        //5. Enter name and email address :

        String timestamp = String.valueOf(System.currentTimeMillis());
        String autoEmail = "mailduy" + timestamp + "@gmail.com";

        String name = "duy123";

        WebElement nameBox = driver.findElement(By.name("name"));

        nameBox.sendKeys(name);

        WebElement passwordBox = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));

        passwordBox.sendKeys(autoEmail);


        //6. Click 'Signup' button

        WebElement signupBtn = driver.findElement(By.cssSelector("[data-qa='signup-button']"));
        signupBtn.click();

        //7. Verify that 'ENTER ACCOUNT INFORMATION' is visible:

        WebElement headerEnterData = driver.findElement(By.xpath("//b[contains(text(),'Enter Account Information')]"));
        System.out.println(headerEnterData.getText());
        Assert.assertTrue(headerEnterData.isDisplayed(), "Error: Can't verify the header!");

        //8. Fill details: Title, Name, Email, Password, Date of birth:

        WebElement gender1 = driver.findElement(By.cssSelector("#id_gender1"));
        WebElement gender2 = driver.findElement(By.cssSelector("#id_gender2"));
        gender1.click();
        driver.findElement(By.cssSelector("#password")).sendKeys("Randompassword@123");

        WebElement dayDropDown = driver.findElement(By.cssSelector("#days"));
        Select selectDay = new Select(dayDropDown);
        selectDay.selectByValue("17");


        WebElement monthDropDown = driver.findElement(By.cssSelector("#months"));
        Select selectMonth = new Select(monthDropDown);
        selectMonth.selectByValue("10");

        WebElement YearDropDown = driver.findElement(By.cssSelector("#years"));
        Select selectYear = new Select(YearDropDown);
        selectYear.selectByValue("2003");


        WebElement checkName = driver.findElement(By.cssSelector("#name"));
        String actualName = checkName.getAttribute("value");
        Assert.assertEquals(name, actualName, "Error: the name is not right");


        WebElement checkEmail = driver.findElement(By.cssSelector("#email"));
        String actualEmail = checkEmail.getAttribute("value");
        Assert.assertEquals(autoEmail, actualEmail, "Error: Email is not right");


        //9. Select checkbox 'Sign up for our newsletter!':

        WebElement checkNewLetter = driver.findElement(By.cssSelector("#newsletter"));
        checkNewLetter.click();

        WebElement checkOption = driver.findElement(By.cssSelector("#optin"));
        checkOption.click();

        //10. Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number

        driver.findElement(By.id("first_name")).sendKeys("Duy");
        driver.findElement(By.id("last_name")).sendKeys("Phan Anh");

        driver.findElement(By.id("company")).sendKeys("Duy Nhat");

        driver.findElement(By.id("address1")).sendKeys("HCMC");

        WebElement countryDropDown = driver.findElement(By.id("country"));
        Select selectCountry = new Select(countryDropDown);
        selectCountry.selectByValue("Canada");

        driver.findElement(By.id("state")).sendKeys("HCM1");

        driver.findElement(By.id("city")).sendKeys("HCM2");

        driver.findElement(By.id("zipcode")).sendKeys("70000");

        driver.findElement(By.id("mobile_number")).sendKeys("0123456789");

        //11. Click 'Create Account button':

        driver.findElement(By.cssSelector("button[data-qa='create-account']")).click();

        //12. Verify that 'ACCOUNT CREATED!' is visible:

        WebElement actualHeader = driver.findElement(By.xpath("//*[contains(text(),'Account Created!')]"));
        System.out.println(actualHeader.getText());
        Assert.assertTrue(actualHeader.isDisplayed(), "Erorr!!");

        //13. Click 'Continue' button

        driver.findElement(By.cssSelector("[data-qa='continue-button']")).click();


        //14.Verify that 'Logged in as username' is visible

        WebElement verifySignUpComplete = driver.findElement(By.xpath("//*[contains(text(),'Logged in as ')]"));
        String actualText = verifySignUpComplete.getText();
        String expectedText = "Logged in as duy123";
        Assert.assertEquals(actualText, expectedText, "Error: !!!");


        //15. Click 'Delete Account' button

        driver.findElement(By.xpath("//*[contains(text(), 'Delete Account')]")).click();

        //16. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button

        WebElement verifyHeaderDelete = driver.findElement(By.xpath("//*[contains(text(), 'Account Deleted!')]"));
        Assert.assertTrue(verifyHeaderDelete.isDisplayed(), "Error!!");

        driver.findElement(By.cssSelector("[data-qa='continue-button']")).click();




    }
}


