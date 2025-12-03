//Войти в систему через социальную сеть Google (Yandex)

package SeleniumWEB_JUnit_Yandex;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class login_Ostrovok_in_Google_Yandex_TestClass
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
    public void login_ostrovok_google_test()
    {
        //Устанавливаем задержку, чтобы драйвер успел прогрузить страницу
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        //Нажимаем на кнопку войти в аккаунт
        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        //Нажимаем на кнопку с логотипом Google
        WebElement check_google = driver.findElement(By.xpath("(//*[@class='Socials-module__social--q3Nwd'])[2]"));
        check_google.click();

        //Переходим на вкладку со входом в Google аккаунт
        Set<String> windowHandles = driver.getWindowHandles();
        String firstTab = (String)windowHandles.toArray()[0];
        String lastTab = (String)windowHandles.toArray()[1];
        driver.switchTo().window(lastTab);

        //Вводим валидный email
        WebElement email_google = driver.findElement(By.xpath("//*[@class='whsOnd zHQkBf']"));
        email_google.sendKeys("nikita.maseev2023@gmail.com");

        //Нажимаем на кнопку войти
        WebElement email_google_open = driver.findElement(By.xpath("(//*[@class='VfPpkd-vQzf8d'])[4]"));
        email_google_open.click();

        //Проверяем, что мы успешно вошли в Google аккаунт
        WebElement itog = driver.findElement(By.xpath("//div[text()='Возможно, этот браузер или приложение небезопасны. ']"));
        assertFalse(itog.isDisplayed());
    }
    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
