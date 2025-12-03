package SeleniumWEB_JUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.TimeUnit;

public class Money_2_TestClass
{
    public static WebDriver driver;

    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win32\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @Test
    public void Money_poisk_2_test1()
    {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");
        driver.manage().window().maximize();

        WebElement check = driver.findElement(By.xpath("//*[@class='CurrencyWidget-module__arrowIcon--3spNE']"));
        check.click();

        WebElement send_money = driver.findElement(By.xpath("(//*[@class='Input-module__control--tqFEn'])[2]"));
        send_money.sendKeys("JPY");

        WebElement find_money = driver.findElement(By.xpath("//div[text()='Японская иена']"));
        find_money.click();

        WebElement itog = driver.findElement(By.xpath("//div[text()='JPY']"));
        assertTrue(itog.isDisplayed());
    }
    @Test
    public void Money_poisk_2_test2()
    {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");
        driver.manage().window().maximize();

        WebElement check = driver.findElement(By.xpath("//*[@class='CurrencyWidget-module__arrowIcon--3spNE']"));
        check.click();

        WebElement send_money = driver.findElement(By.xpath("(//*[@class='Input-module__control--tqFEn'])[2]"));
        send_money.sendKeys("Японская иена");

        WebElement find_money = driver.findElement(By.xpath("//div[text()='Японская иена']"));
        find_money.click();

        WebElement itog = driver.findElement(By.xpath("//div[text()='JPY']"));
        assertTrue(itog.isDisplayed());
    }
    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
