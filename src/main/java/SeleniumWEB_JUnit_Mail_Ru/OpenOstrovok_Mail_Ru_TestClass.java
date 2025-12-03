//Запуск веб-приложения в браузере (Mail.ru)

package SeleniumWEB_JUnit_Mail_Ru;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OpenOstrovok_Mail_Ru_TestClass
{
    //Объявляем переменную типа драйвер
    public static WebDriver driver;

    //Предварительно инициализируем драйвер
    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win32\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Users\\79271\\AppData\\Local\\Mail.Ru\\Atom\\Application\\atom.exe");
        driver = new ChromeDriver(options);
    }
    @Test
    public void test_open_ostrovok()
    {
        //Открываем браузер
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");
        //Проверяем, что страница веб приложения открылась
        assertEquals("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143", driver.getCurrentUrl());
    }
    //После выполнения теста закрываем браузер
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
