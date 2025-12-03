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

public class LoginTestClass
{
    public static WebDriver driver;
    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win32\\chromedriver.exe");
        driver = new ChromeDriver();
    }
    @Test
    public void test_login_ostrovok()
    {
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        WebElement email_check = driver.findElement(By.xpath("//*[@data-testid='user-widget-sign-in-email-input']"));
        email_check.sendKeys("nikita.maseev.2003@mail.ru");

        WebElement pass_check = driver.findElement(By.name("pass"));
        pass_check.sendKeys("Nikitanikita.maseev2003");

        WebElement loginButton = driver.findElement(By.xpath("//*[@data-testid='user-widget-sign-in-button']"));
        loginButton.click();

        WebElement userb = driver.findElement(By.xpath("//*[@class='Control-module__username--3qcGq']"));
        assertTrue(userb.isDisplayed());
    }
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
