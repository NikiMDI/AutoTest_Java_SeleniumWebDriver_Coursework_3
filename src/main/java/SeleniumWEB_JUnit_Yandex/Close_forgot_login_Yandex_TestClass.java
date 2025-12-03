//Проверить работоспособность кнопки "Закрыть" (Yandex)
package SeleniumWEB_JUnit_Yandex;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Close_forgot_login_Yandex_TestClass
{
    //Объявляем переменную типа драйвер
    public static WebDriver driver;

    //Предварительно инициализируем драйвер
    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win64\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Users\\79271\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
        driver = new ChromeDriver(options);
    }

    @Test
    public void close_forgon_login_test()
    {
        //Устанавливаем ограничениеЮ чтобы драйвер успел прогрузить страничку
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        //Нажимаем на кнопку войти в аккаунт.
        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        //Нажимаем на кнопку "Забыли пароль ?"
        WebElement check_help_password = driver.findElement(By.xpath("//*[@data-testid='user-widget-reset-password-link']"));
        check_help_password.click();

        //Написать валидный email зарегистрированный в системе
        WebElement write_email = driver.findElement(By.xpath("//*[@data-testid='user-widget-reset-password-email-input']"));
        write_email.sendKeys("nikita.maseev.2003@mail.ru");

        //Нажать на кнопку "Восстановить пароль"
        WebElement reset_password = driver.findElement(By.xpath("//*[@data-testid='user-widget-reset-password-button']"));
        reset_password.click();

        //Нажимаем на кнопку закрыть
        WebElement close = driver.findElement(By.xpath("//div[text()='Закрыть']"));
        close.click();

        //Проверяем, что диалоговое окнос отправкой письма о восстановлении пароля на почту закрыто.
        assertTrue(close.isDisplayed());
    }

    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
