package test_cases;

import org.testng.annotations.Test;
import pages.cartPage;

public class testCase11 extends testBase{

//    Test Case 11: Verify Subscription in Cart page
//1. Launch browser
//2. Navigate to url 'http://automationexercise.com'
//            3. Verify that home page is visible successfully
//4. Click 'Cart' button and scroll down to footer
//5. Verify text 'SUBSCRIPTION'
//            6. Enter email address in input and click arrow button
//7. Verify success message 'You have been successfully subscribed!' is visible

    String email = "duy238@gmail.com";
    @Test
    public void run(){

        verifyHomePageUrl();
        verifyHomePageVisible();
        cartPage cart_page = new cartPage(driver);

        cart_page.verifyCartPage();
        cart_page.verifySubscription(email);

    }

}
