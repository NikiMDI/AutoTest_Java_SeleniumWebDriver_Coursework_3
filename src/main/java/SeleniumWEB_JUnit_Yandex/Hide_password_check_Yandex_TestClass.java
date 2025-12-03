//Проверить, что при нажатии кнопки "показать пароль" у нас отображается текст пароля (Yandex)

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

public class Hide_password_check_Yandex_TestClass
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
    public void test_hide_password_check()
    {
        //Устанавливаем задержку, чтобы драйвер успел прогрузить страницу
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        //Нажимаем на кнопку войти в аккаунт
        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        //Вводим валидный пароль, зарегистрированный в системе
        WebElement pass_check = driver.findElement(By.name("pass"));
        pass_check.sendKeys("Nikitanikita.maseev2003");

        //Нажимаем на кнопку "Показать пароль"
        WebElement hide_pass = driver.findElement(By.xpath("//*[@class='Input-module__icon--JlN8U Input-module__icon_clickable--AWbyJ']"));
        hide_pass.click();

        //Проверяем, что вместо точек мы видим валидный текст пароля
        WebElement itog = driver.findElement(By.xpath("//*[@data-testid='user-widget-sign-in-password-input']"));
        assertTrue(itog.isDisplayed());
    }

    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
