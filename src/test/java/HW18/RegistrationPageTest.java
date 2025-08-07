package HW18;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import urls.Links;
import utils.DriverSetUp;

import java.time.Duration;
import java.util.concurrent.TimeUnit;


public class RegistrationPageTest {
    @Test
    public void testUserRegistrateWithValidDataTU02() throws InterruptedException {
        WebDriver driver = DriverSetUp.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        registrationPage.openRegistrationPage();
        registrationPage.enterFirstName("Ivan4");
        registrationPage.enterLastName("Ivanov4");
        registrationPage.enterDateOfBirth("01.01.1992");
        registrationPage.enterEmail("ivan4@a.com");
        registrationPage.enterPassword("Ivan40101");
        registrationPage.enterPasswordConfirmation("Ivan40101");
        registrationPage.clickSubmitButton();

        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("https://qa-course-01.andersenlab.com/login"));

        registrationPage.getDriver().quit();
    }
}
