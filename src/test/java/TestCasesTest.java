import com.google.common.annotations.VisibleForTesting;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import urls.Links;
import utils.DriverSetUp;

public class TestCasesTest {

    public static void main(String[] args) throws InterruptedException {
        // Why don't they work together when methods have driver.quit(); inside?
        // Problem is that driver closed, but...
        testUserRegistrateWithValidDataTU02();
        testUserCannotRegistrateWithEmptyFormTU03();
        testUserCanSignInAccountTU10();
        testUserCannotSignInAccountTU11();
        DriverSetUp.getDriver().quit();
    }

    public static void testUserRegistrateWithValidDataTU02() throws InterruptedException {
        WebDriver driver = DriverSetUp.getDriver();
        driver.get(Links.REGISTRATION_PAGE.getLink());
        driver.findElement(By.name("firstName")).sendKeys("TestName");
        driver.findElement(By.name("lastName")).sendKeys("TestLastName");
        driver.findElement(By.name("dateOfBirth")).sendKeys("01.01.1990");
        driver.findElement(By.name("dateOfBirth")).sendKeys(Keys.ENTER);
        driver.findElement(By.name("email")).sendKeys("test@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Qwerty123");
        driver.findElement(By.name("passwordConfirmation")).sendKeys("Qwerty123");

        WebElement button = driver.findElement(By.xpath("(//button[@type=\"submit\"])"));
        button.click();

        Thread.sleep(2000);
        // driver.quit();
    }

    //TU03
    public static void testUserCannotRegistrateWithEmptyFormTU03() throws InterruptedException {
        WebDriver driver = DriverSetUp.getDriver();
        driver.get(Links.REGISTRATION_PAGE.getLink());
        WebElement button = driver.findElement(By.xpath("(//button[@type=\"submit\"])"));
        Thread.sleep(1000);
        button.click();
        Thread.sleep(2000);
        //  driver.quit();
    }

    //TU10
    public static void testUserCanSignInAccountTU10() throws InterruptedException {
        WebDriver driver = DriverSetUp.getDriver();
        driver.get(Links.SIGN_IN_PAGE.getLink());
        driver.findElement(By.name("email")).sendKeys("test@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Qwerty123");

        WebElement button = driver.findElement(By.xpath("(//button[@type=\"submit\"])"));
        button.click();

        Thread.sleep(2000);
        //   driver.quit();
    }

    public static void testUserCannotSignInAccountTU11() throws InterruptedException {
        WebDriver driver = DriverSetUp.getDriver();
        driver.get(Links.SIGN_IN_PAGE.getLink());

        WebElement button = driver.findElement(By.xpath("(//button[@type=\"submit\"])"));
        button.click();

        Thread.sleep(2000);
        //   driver.quit();
    }
}
