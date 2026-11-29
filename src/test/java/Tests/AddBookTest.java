package Tests;

import Base.BaseTest;
import Base.ExcelReader;
import Pages.*;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class AddBookTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() throws InterruptedException, IOException {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.com/");
        excelReader = new ExcelReader("src/main/resources/TestData.xlsx");

        homePage = new HomePage();
        sidebarPage = new SidebarPage();
        loginPage = new LoginPage();
        profilePage = new ProfilePage();
        bookStorePage = new BookStorePage();
        bookDetailsPage = new BookDetailsPage();

        homePage.clickOnCard("Book Store Application");
        sidebarPage.clickOnButton("Login");
        logIn();
        profilePage.clickOnGoToBookstoreButton();

    }

    @Test(priority = 1)
    public void userCanAddBook() throws InterruptedException {

        scrollToElement(bookStorePage.book1);
        wait.until(ExpectedConditions.elementToBeClickable(bookStorePage.book1));
        bookStorePage.selectBook1();
        scrollToElement(bookDetailsPage.addToCollectionButton);
        wait.until(ExpectedConditions.elementToBeClickable(bookDetailsPage.addToCollectionButton));
        bookDetailsPage.clickOnaddToCollectionButton();
        driver.navigate().refresh();
        bookDetailsPage.clickOnBackToBookstoreButton();
        bookStorePage.selectBook2();
        scrollToElement(bookDetailsPage.addToCollectionButton);
        bookDetailsPage.clickOnaddToCollectionButton();
        driver.navigate().refresh();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        sidebarPage.clickOnButton("Profile");

        Assert.assertTrue(profilePage.book1.isDisplayed());
        Assert.assertTrue(profilePage.book2.isDisplayed());

    }

    @AfterMethod
    public void tearDown() {
    //    driver.quit();
    }

}

