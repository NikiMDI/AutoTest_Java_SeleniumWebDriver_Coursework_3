package SeleniumWEB_JUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class login_Ostrovok_in_Google_TestClass
{
    public static WebDriver driver;

    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win32\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @Test
    public void login_ostrovok_google_test()
    {
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        WebElement check_google = driver.findElement(By.xpath("(//*[@class='Socials-module__social--q3Nwd'])[2]"));
        check_google.click();

        Set<String> windowHandles = driver.getWindowHandles();
        String firstTab = (String)windowHandles.toArray()[0];
        String lastTab = (String)windowHandles.toArray()[1];
        driver.switchTo().window(lastTab);

        WebElement email_google = driver.findElement(By.xpath("//*[@class='whsOnd zHQkBf']"));
        email_google.sendKeys("nikita.maseev2023@gmail.com");

        WebElement email_google_open = driver.findElement(By.xpath("(//*[@class='VfPpkd-vQzf8d'])[4]"));
        email_google_open.click();

        WebElement itog = driver.findElement(By.xpath("//div[text()='Возможно, этот браузер или приложение небезопасны. ']"));
        assertFalse(itog.isDisplayed());
    }

    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
