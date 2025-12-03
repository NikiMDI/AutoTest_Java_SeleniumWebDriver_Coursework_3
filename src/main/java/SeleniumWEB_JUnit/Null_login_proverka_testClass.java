package SeleniumWEB_JUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.TimeUnit;

public class Null_login_proverka_testClass
{
    public static WebDriver driver;

    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win32\\chromedriver.exe");
        driver = new ChromeDriver();
    }
    @Test
    public void test_null_login()
    {
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        WebElement loginButton = driver.findElement(By.xpath("//*[@data-testid='user-widget-sign-in-button']"));
        loginButton.click();

        WebElement error_button = driver.findElement(By.xpath("//*[@class='Authorization-module__error--17cEq']"));
        assertTrue(error_button.isDisplayed());
    }
    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
