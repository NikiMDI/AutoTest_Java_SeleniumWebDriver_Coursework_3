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

public class Close_forgot_login_TestClass
{
    public static WebDriver driver;

    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win32\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @Test
    public void close_forgon_login_test()
    {
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        WebElement check_help_password = driver.findElement(By.xpath("//*[@data-testid='user-widget-reset-password-link']"));
        check_help_password.click();

        WebElement write_email = driver.findElement(By.xpath("//*[@data-testid='user-widget-reset-password-email-input']"));
        write_email.sendKeys("nikita.maseev.2003@mail.ru");

        WebElement reset_password = driver.findElement(By.xpath("//*[@data-testid='user-widget-reset-password-button']"));
        reset_password.click();

        WebElement close = driver.findElement(By.xpath("//div[text()='Закрыть']"));
        close.click();

        assertTrue(close.isDisplayed());

    }

    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
