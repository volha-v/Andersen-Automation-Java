package HW16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import urls.Links;
import utils.DriverSetUp;

public class ParametersTest {
    /*Task5:
        Solve the previous task using the @Parameters annotation.
        Also, create an additional XML file testngParametersHome.xml to work with this test.*/

    @Test
    @Parameters({"email", "password"})
    public void checkLogins(String email, String password) throws InterruptedException {
        WebDriver driver = DriverSetUp.getDriver();
        driver.get(Links.SIGN_IN_PAGE.getLink());
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);

        WebElement button = driver.findElement(By.xpath("(//button[@type=\"submit\"])"));
        button.click();

        Thread.sleep(2000);
    }
}
