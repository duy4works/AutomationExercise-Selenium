package test_cases;

import org.testng.annotations.Test;
import pages.homePage;

public class testCase10 extends testBase{

//    Test Case 10: Verify Subscription in home page
//1. Launch browser
//2. Navigate to url 'http://automationexercise.com'
//3. Verify that home page is visible successfully
//4. Scroll down to footer
//5. Verify text 'SUBSCRIPTION'
//6. Enter email address in input and click arrow button
//7. Verify success message 'You have been successfully subscribed!' is visible

    String email = "duy238@gmail.com";
    @Test
    public void run(){

        verifyHomePageUrl();
        verifyHomePageVisible();

        homePage home_page = new homePage(driver);

        home_page.verifySubscription(email);



    }

}
