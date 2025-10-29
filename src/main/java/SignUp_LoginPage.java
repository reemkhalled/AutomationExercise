import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUp_LoginPage extends Page_Base{

    //Adding constructor to initialize the method without void
    public SignUp_LoginPage(WebDriver driver) {
        super(driver);
    }

    By name_field = By.name("name");

    public void Enter_name(){
        //If I want to wait before enter the field test
        Wait(name_field);
        Enter_text(name_field , "Reem");
    }

    By email_field = By.cssSelector("input[data-qa='signup-email']");

    public void enter_email(){
        Enter_text(email_field , "reemkhaledt@gmail.com");
    }

    By signup_button = By.cssSelector("button[data-qa='signup-button']");

    public void signUp_button(){
        Click_button(signup_button);
    }

}
