import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Home_Page extends Page_Base{

    //constructor for Page_Base
    public Home_Page(WebDriver driver) {
        super(driver);
    }

    //change here in Class By *...*
    By Signup = By.className("fa-lock");
    public void Signup_login_button(){
    Click_button(Signup);
    }
}
