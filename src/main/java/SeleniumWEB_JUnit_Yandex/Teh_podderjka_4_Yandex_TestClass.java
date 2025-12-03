//Набрать валидные данные в обращении и отправить письмо (Yandex)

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

public class Teh_podderjka_4_Yandex_TestClass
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
    public void Teh_podderjka_4_test()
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

        //Выбираем кнопку "У меня ещё нет бронирования"
        WebElement button = driver.findElement(By.xpath("(//*[@class='zenradiobutton-styled-radiobutton'])[1]"));
        button.click();

        //Набираем валидный email.
        WebElement email = driver.findElement(By.xpath("(//*[@class='zenforminputcontrol '])[1]"));
        email.sendKeys("nikita.maseev2023@gmail.com");

        //Набираем номер бронирования
        WebElement nomer = driver.findElement(By.xpath("(//*[@class='zenforminputcontrol '])[2]"));
        nomer.sendKeys("123");

        //Набираем номер рейса
        WebElement nomer2 = driver.findElement(By.xpath("(//*[@class='zenforminputcontrol '])[3]"));
        nomer2.sendKeys("SU 1234");

        //Набираем время
        WebElement time = driver.findElement(By.xpath("(//*[@class='zenforminputcontrol '])[4]"));
        time.sendKeys("12:30");

        //Пишем дополнительный комментарий к обращению
        WebElement button5 = driver.findElement(By.xpath("//*[@class='zenformtextareacontrol']"));
        button5.sendKeys("abcd");

        //Нажимаем кнопку отправить
        WebElement button2 = driver.findElement(By.xpath("//*[@class='zenfeedbackform-submit-button button-view-primary button-size-m ']"));
        button2.click();

        //НАжимаем на кнопку отправить
        WebElement itog = driver.findElement(By.xpath("//button[text()='Отправить']"));
        itog.click();

        //Проверяем, что у нас работает кнопка при отправке сообщения и у нас появилось сообщение об успешной отправке в тех. поддержку.
        WebElement itog2 = driver.findElement(By.xpath("//*[@class='zenfeedback-success-title']"));
        assertTrue(itog2.isDisplayed());
    }

    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
