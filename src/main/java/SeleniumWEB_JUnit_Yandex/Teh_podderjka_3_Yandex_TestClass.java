//Проверить отправку обращения в тех. поддержку с пустыми полями. (Yandex)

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

public class Teh_podderjka_3_Yandex_TestClass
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
    public void Teh_podderjka_3_test()
    {
        //Делаем окно максимального размера
        driver.manage().window().maximize();

        //Делаем задержку, чтобы браузер прогрузился.
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        //Находим кнопку "Задать вопрос".
        WebElement check = driver.findElement(By.xpath("//*[@class='SupportWidget-module__arrow--Qil-T']"));
        check.click();

        //Находим кнопку "Форма обратной связи".
        WebElement check2 = driver.findElement(By.xpath("//div[text()='Форма обратной связи']"));
        check2.click();

        //Делаем задержку, чтобы браузер прогрузился на новой странице.
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Находим кнопку "Отправить"
        WebElement in_buttor = driver.findElement(By.xpath("//button[text()='Отправить']"));
        in_buttor.click();

        //Проверяем, что появилось сообщение, что поля не были заполнены.
        WebElement itog = driver.findElement(By.xpath("(//*[@class='zenforminput-errormessage'])[1]"));
        assertTrue(itog.isDisplayed());
    }

    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
