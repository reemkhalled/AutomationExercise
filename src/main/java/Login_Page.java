import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Page extends Page_Base{
    public Login_Page(WebDriver driver) {
        super(driver);
    }

    By email_address = By.cssSelector("input[data-qa='login-email']");
    public void enter_email_address(String email){
        Wait(email_address);
        Enter_text(email_address, email);
    }

    By login_pass = By.cssSelector("input[data-qa='login-password']");
    public void enter_login_pass(String password){
        Enter_text(login_pass, password);
    }

    By login_button =By.cssSelector("button[data-qa='login-button']");
    public void click_login_button(){
        Click_button(login_button);
    }
}
