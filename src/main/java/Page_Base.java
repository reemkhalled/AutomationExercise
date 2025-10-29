import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Page_Base {
    WebDriver driver;
    //Constructor method
    public Page_Base(WebDriver driver){
        this.driver = driver;
    }
    public void Enter_text(By element_locator , String text){
        driver.findElement(element_locator).sendKeys(text);
    }
    public void Click_button(By element_locator){
        /*driver.findElement(element_locator).clear();*/
        driver.findElement(element_locator).click();
    }
    public void Wait(By element_locator){
        new WebDriverWait(driver , Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(element_locator));
    }
    public void select_by_index(By element_locator , int index){
        Select select = new Select(driver.findElement(element_locator));
        select.selectByIndex(index);
    }
    public void select_by_value(By element_locator , String value){
        Select select = new Select(driver.findElement(element_locator));
        select.selectByValue(value);
    }
    public void select_by_visible(By element_locator , String visible){
        Select select = new Select(driver.findElement(element_locator));
        select.selectByVisibleText(visible);
    }
}
