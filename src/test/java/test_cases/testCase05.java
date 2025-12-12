package test_cases;

import org.testng.annotations.Test;
import pages.signUpPage;

import static pages.loginPage.authEmail;
import static pages.loginPage.authName;

public class testCase05 extends testBase{

    @Test
    public void run(){

            verifyHomePageUrl();
            verifyHomePageVisible();
            signUpPage signUp = new signUpPage(driver);
            signUp.verifySignUpPage();
            signUp.verifySignUp(authName, authEmail);

    }

}
