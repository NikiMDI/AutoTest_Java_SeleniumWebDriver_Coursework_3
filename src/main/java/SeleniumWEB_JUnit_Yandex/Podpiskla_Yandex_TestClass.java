//Путешествуйте выгоднее! (Yandex)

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

public class Podpiskla_Yandex_TestClass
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
    public void Podpiska_test()
    {
        //Делаем окно максимального размера
        driver.manage().window().maximize();

        //Делаем задержку, чтобы браузер прогрузился.
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        //Найдём поле ввода email и введём валидный email
        WebElement button1 = driver.findElement(By.id("goog_17486145"));
        button1.sendKeys("nikita.maseev.2003@mail.ru");

        //Нажмём на кнопку с обработкой персональных данных
        WebElement button2 = driver.findElement(By.xpath("//*[class='zencheckbox-styled-checkbox']"));
        button2.click();

        //Нажмём на кнопку "Найти"
        WebElement button3 = driver.findElement(By.xpath("//*[class='zenemailcollectorV2-button button-view-primary button-size-l']"));
        button3.click();

        //Проверим что успешно подписались
        assertTrue(button3.isDisplayed());
    }
    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
