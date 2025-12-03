//Войти в систему через социальную сеть Одноклассники (Yandex)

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

import static org.junit.jupiter.api.Assertions.assertTrue;

public class login_Ostrovok_in_Odnoklassniki_Yandex_TestClass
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
    public void login_ostrovok_odnoklassniki_test()
    {
        //Устанавливаем задержку, чтобы драйвер успел прогрузить страницу
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        //Нажимаем на кнопку войти в аккаунт
        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        //Нажимаем на кнопку с логотипом социальной сети "Одноклассники"
        WebElement check_odnoklassniki = driver.findElement(By.xpath("(//*[@class='Socials-module__social--q3Nwd'])[1]"));
        check_odnoklassniki.click();

        //Переходим во вкладку для входа в аккаунт социальной сети
        Set<String> windowHandles = driver.getWindowHandles();
        String firstTab = (String)windowHandles.toArray()[0];
        String lastTab = (String)windowHandles.toArray()[1];
        driver.switchTo().window(lastTab);

        //Вводим валидный логин
        WebElement login_input = driver.findElement(By.xpath("//input[@id='field_email']"));
        login_input.sendKeys("89378130516");

        //Вводим валидный пароль
        WebElement password_input = driver.findElement(By.xpath("//input[@id='field_password']"));
        password_input.sendKeys("Blablablajujuju1980");

        //Нажимаем на кнопку войти в аккаунт
        WebElement open_input_login = driver.findElement(By.xpath("//input[@class='button-pro __wide form-actions_yes']"));
        open_input_login.click();

        //Проверяем, что мы успешно вошли в аккаунт
        WebElement itog = driver.findElement(By.xpath("//div[text()='Войти']"));
        assertTrue(itog.isDisplayed());
    }

    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
