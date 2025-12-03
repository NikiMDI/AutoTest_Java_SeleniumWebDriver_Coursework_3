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
import static org.junit.jupiter.api.Assertions.assertTrue;

public class login_Ostrovok_in_Odnoklassniki_TestClass
{
    public static WebDriver driver;

    @BeforeAll
    public static void setUP()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79271\\IdeaProjects\\CouesrWork2\\chromedriver-win32\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @Test
    public void login_ostrovok_odnoklassniki_test()
    {
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://ostrovok.ru/?sid=69e73609-7b6c-427e-b091-cb4dcd7e8143");

        WebElement check = driver.findElement(By.className("Control-module__arrowIcon--1g5ir"));
        check.click();

        WebElement check_odnoklassniki = driver.findElement(By.xpath("(//*[@class='Socials-module__social--q3Nwd'])[1]"));
        check_odnoklassniki.click();

        Set<String> windowHandles = driver.getWindowHandles();
        String firstTab = (String)windowHandles.toArray()[0];
        String lastTab = (String)windowHandles.toArray()[1];
        driver.switchTo().window(lastTab);

        WebElement login_input = driver.findElement(By.xpath("//input[@id='field_email']"));
        login_input.sendKeys("89378130516");

        WebElement password_input = driver.findElement(By.xpath("//input[@id='field_password']"));
        password_input.sendKeys("Blablablajujuju1980");

        WebElement open_input_login = driver.findElement(By.xpath("//input[@class='button-pro __wide form-actions_yes']"));
        open_input_login.click();

        WebElement itog = driver.findElement(By.xpath("//div[text()='Войти']"));
        assertTrue(itog.isDisplayed());
    }

    @AfterAll
    public static void off_open()
    {
        driver.quit();
    }
}
