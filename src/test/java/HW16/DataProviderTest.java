package HW16;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import urls.Links;
import utils.DriverSetUp;

public class DataProviderTest {
/*Task4
Pre-create three users for our website.
Написать тест используя @DataProvider который будет проверять логин этих трех пользователей.
https://qa-course-01.andersenlab.com/login*/

    @Test(dataProvider = "logIn", alwaysRun = true)
    public void checkLogins(String email, String password) throws InterruptedException {
        WebDriver driver = DriverSetUp.getDriver();
        driver.get(Links.SIGN_IN_PAGE.getLink());
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);

        WebElement button = driver.findElement(By.xpath("(//button[@type=\"submit\"])"));
        button.click();

        Thread.sleep(2000);
    }

    @DataProvider(name = "logIn")
    public Object[][] users() {
        return new Object[][]
                {
                        {"test1@gmail.com", "Qwerty111"},
                        {"test2@gmail.com", "Qwerty222"},
                        {"test3@gmail.com", "Qwerty333"}
                };
    }
}
