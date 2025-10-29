import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class user_Register extends Test_Base{
    Home_Page HomePageObj ;
    SignUp_LoginPage SignUpLoginPageObj ;
    SignUpPage SignUpPageObj ;
    Login_Page Login_PageObj ;

    @Test ( priority = 1)
    public void run_signup_test(){
        HomePageObj = new Home_Page(driver);
        HomePageObj.Signup_login_button();
        SignUpLoginPageObj = new SignUp_LoginPage(driver);
        SignUpLoginPageObj.Enter_name();
        SignUpLoginPageObj.enter_email();
        SignUpLoginPageObj.signUp_button();
        SignUpPageObj = new SignUpPage(driver);
        SignUpPageObj.click_gender();
        SignUpPageObj.enter_pass();
        SignUpPageObj.select_day();
        SignUpPageObj.select_month();
        SignUpPageObj.select_year();
        SignUpPageObj.enter_first_name();
        SignUpPageObj.enter_last_name();
        SignUpPageObj.enter_company();
        SignUpPageObj.enter_address();
        SignUpPageObj.select_country();
        SignUpPageObj.enter_state();
        SignUpPageObj.enter_city();
        SignUpPageObj.enter_zip_code();
        SignUpPageObj.enter_mob_number();
        SignUpPageObj.click_create_acc();
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData(){
        return new Object[][]{
                {"reemkhaledt@gmail.com","reem12345", true},
                {"wrong@email.com","reem12345", true},
                {"reemkhaledt@gmail.com","wrongPass", true},
        };
    }
    @Test(dataProvider = "loginData", priority = 2)
    public void run_login_test(String email, String password, boolean expectedResult){
       HomePageObj = new Home_Page(driver);
        HomePageObj.Signup_login_button();
        Login_PageObj = new Login_Page(driver);
        Login_PageObj.enter_email_address(email);
        Login_PageObj.enter_login_pass(password);
        Login_PageObj.click_login_button();
        boolean actualResult;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement logoutButton = wait.until(ExpectedConditions.
                    visibilityOfElementLocated(By.cssSelector("a[href='/logout']")));
            actualResult = logoutButton.isDisplayed();
        }
        catch (TimeoutException e) {
            try {
                WebElement errorMessage = wait.until(ExpectedConditions.
                        visibilityOfElementLocated(By.cssSelector("p[style='color: red;']")));
                String actualText = errorMessage.getText().trim().toLowerCase();
                String expectedText = "Your email or password is incorrect!";
                actualResult = errorMessage.isDisplayed();
            }
            catch (TimeoutException e1) {
                actualResult = false;
            }
        }
        Assert.assertEquals(actualResult,expectedResult);
    }
}