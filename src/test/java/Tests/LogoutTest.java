package Tests;

import Base.BaseTest;
import Base.ExcelReader;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.ProfilePage;
import Pages.SidebarPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class LogoutTest extends BaseTest {

    String validUsername, validPassword;
    @BeforeMethod
    public void pageSetUp() throws InterruptedException, IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.com/");
        excelReader = new ExcelReader("/Users/jetza92/Downloads/TestData.xlsx");

        // Kada inicijalizujemo stranice ne prosledjujemo driver
        homePage = new HomePage();
        sidebarPage = new SidebarPage();
        loginPage = new LoginPage();
        profilePage = new ProfilePage();

        homePage.clickOnCard("Book Store Application");
        sidebarPage.clickOnButton("Login");

    }

    @Test(priority = 1)
    public void userCanLogOut() {
        logIn();
        profilePage.logOutButton().click();
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/login");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
