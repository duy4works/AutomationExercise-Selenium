package test_cases;

import org.testng.annotations.Test;
import pages.contactUsPage;
import pages.loginPage;

public class testCase06 extends testBase{

    String name = "Duy";
    String email = "duy123123123@gmail.com";
    String subject = "Need help";
    String message = "asdasaasvasdasdadad";

    @Test
    public void run(){
        verifyHomePageUrl();
        verifyHomePageVisible();

        contactUsPage ctPage = new contactUsPage(driver);

        ctPage.verifyContactUsPage();
        ctPage.verifySubmitForm(name, email,subject, message);

    }

}
