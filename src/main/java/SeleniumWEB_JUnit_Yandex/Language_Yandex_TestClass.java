//Выбрать другой иностранный язык на сайте (Yandex)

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

public class Language_Yandex_TestClass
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
    public void language_test()
    {
        //Делаем окно максимального размера
        driver.manage().window().maximize();

        //Делаем задержку, чтобы страница успела прогрузиться
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");
        driver.manage().window().maximize();

        //Находим логотип с иностранным языком
        WebElement check = driver.findElement(By.xpath("//*[@class='LanguageWidget-module__arrowIcon--3f6ba']"));
        check.click();

        //Находим из списка нужный иностранный язык
        WebElement find_language = driver.findElement(By.xpath("//div[text()='English']"));
        find_language.click();

        //Проверяем, что у нас успешно выбран нужный язык
        WebElement itog = driver.findElement(By.xpath("//div[text()='English']"));
        assertTrue(itog.isDisplayed());
    }

    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
