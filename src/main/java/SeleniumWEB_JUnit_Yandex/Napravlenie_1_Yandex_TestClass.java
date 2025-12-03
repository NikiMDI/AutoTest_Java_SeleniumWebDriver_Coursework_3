//Выбрать направление (Yandex)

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

public class Napravlenie_1_Yandex_TestClass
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
    public void Napravlenie_test()
    {
        //Делаем окно максимального размера
        driver.manage().window().maximize();

        //Делаем задержку, чтобы браузер прогрузился.
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        //Выберим направление
        WebElement button1 = driver.findElement(By.xpath("(//*[@class='Input-module__controlLine--2dQ2p'])[1]"));
        button1.click();

        //Выберим интересующий регион
        WebElement button2 = driver.findElement(By.xpath("//div[text()='Стамбул, Турция']"));
        button2.click();

        //Перейдём в ячейку с датой отправки
        WebElement button3 = driver.findElement(By.xpath("(//*[@class='Input-module__controlLine--2dQ2p'])[2]"));
        button3.click();

        //Выберим дату отправки: (16.04.2024)
        WebElement button4 = driver.findElement(By.xpath("(//div[text()='16'])[1]"));
        button4.click();

        //Перейдём в ячейку с датой прибытия
        WebElement button5 = driver.findElement(By.xpath("(//*[@class='Input-module__controlLine--2dQ2p'])[3]"));
        button5.click();

        //Выберим дату прибытия: (30.04.2024)
        WebElement button6 = driver.findElement(By.xpath("(//div[text()='30'])[1]"));
        button6.click();

        //Перейдём в ячейку с количеством людей в номере
        WebElement button7 = driver.findElement(By.xpath("(//*[@class='Input-module__controlLine--2dQ2p'])[4]"));
        button7.click();

        //Увеличим число людей в номере на одного
        WebElement button8 = driver.findElement(By.xpath("//button[text()='+']"));
        button8.click();

        //Выберим ребёнка
        WebElement button9 = driver.findElement(By.xpath("//*[@class='NativeSelect-module__select--1PIS7']"));
        button9.sendKeys("17");

        //Нажмём на кнопку "Готово"
        WebElement button10 = driver.findElement(By.xpath("(//*[@class='Button-module__content--2FF16'])[2]"));
        button10.click();

        //Нажмём на кнопку "Найти"
        WebElement button11 = driver.findElement(By.xpath("(//*[@class='Button-module__content--2FF16'])[1]"));
        button11.click();

        //Проеверим, что мы успешно перешли во вкладку списка отелей
        WebElement button12 = driver.findElement(By.xpath("(//p[text()='Стамбул, Турция'])[1]"));
        assertTrue(button12.isDisplayed());
    }
    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
