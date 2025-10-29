import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage extends Page_Base{

    //constructor for Page_Base
    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    By gender = By.cssSelector("#id_gender2");
    public void click_gender(){
        Click_button(gender);
    }

    By pass_field = By.cssSelector("input[data-qa='password']");
    public void enter_pass(){
        Enter_text(pass_field ,"reem12345");
    }

    By day = By.id("days");
    public void select_day(){
        select_by_value(day, "18");
    }

    By month = By.id("months");
    public void select_month(){
        select_by_visible(month ,"December");
    }

    By year = By.id("years");
    public void select_year(){
        select_by_index(year , 25);
    }

    By first_name = By.cssSelector("input[data-qa='first_name']");
    public void enter_first_name(){
        Enter_text(first_name, "Reem");
    }

    By last_name = By.cssSelector("input[data-qa='last_name']");
    public void enter_last_name(){
        Enter_text(last_name, "Khaled");
    }

    By company = By.cssSelector("input[data-qa='company']");
    public void enter_company(){
        Enter_text(company, "EraaSoft");
    }

    By address = By.cssSelector("input[data-qa='address']");
    public void enter_address(){
        Enter_text(address, "Dokki,Giza");
    }

    By country = By.id("country");
    public void select_country(){
        select_by_visible(country ,"Canada");
    }

    By state = By.cssSelector("input[data-qa='state']");
    public void enter_state(){
        Enter_text(state, "Alberta");
    }

    By city = By.cssSelector("input[data-qa='city']");
    public void enter_city(){
        Enter_text(city, "Red Deer");
    }

    By zip_code = By.cssSelector("input[data-qa='zipcode']");
    public void enter_zip_code(){
        Enter_text(zip_code, "12345");
    }

    By mobile_number = By.cssSelector("input[data-qa='mobile_number']");
    public void enter_mob_number(){
        Enter_text(mobile_number, "01158568901");
    }

    By create_acc = By.cssSelector("button[data-qa='create-account']");
    public void click_create_acc(){
        Click_button(create_acc);
    }
}
