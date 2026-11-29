package Tests;

import Base.BaseTest;
import Base.ExcelReader;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class WebTablesTest extends BaseTest {

    ExcelReader excelReader = new ExcelReader("/Users/jetza92/Downloads/WebTables.xlsx");

    public WebTablesTest() throws IOException {
    }


    @BeforeMethod
    public void pageSetUp() throws InterruptedException, IOException {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.com/");


        homePage = new HomePage();
        sidebarPage = new SidebarPage();
        webTablesPage = new WebTablesPage();

        homePage.clickOnCard("Elements");
        sidebarPage.clickOnButton("Web Tables");
    }

    @Test(priority = 1)
    public void addOneRecord() throws InterruptedException {
        String firstName = excelReader.getStringData("Sheet1", 1, 0);
        String lastName = excelReader.getStringData("Sheet1", 1, 1);
        String email = excelReader.getStringData("Sheet1", 1, 2);
        String age = String.valueOf(excelReader.getStringData("Sheet1", 1, 3));
        String salary = String.valueOf(excelReader.getStringData("Sheet1", 1, 4));
        String department = excelReader.getStringData("Sheet1", 1, 5);

        // Kada kreiram novog korisnika, taj korisnik se doda u novi red
        // ispod postojecih korisnika
        // Iz tog razloga bismo koristili .get(3) kada hocemo da dohvatimo taj red
        // jer je novi korisnik u 4. redu
        // U nekoj idealnoj situaciji na testnim okruzenjima bismo brisali
        // sve rekorde pre nego sto dodamo nove
        // Ako bismo testirali na visim okruzenjima onda ne bismo smeli da brisemo
        // rekorde, ali u tom slucaju bismo proverili koliko rekorda
        // postoji pre nego sto mi dodamo novi
        // Zato kreiramo promenljivu koja ce da proveri koliko ima trenutno rekorda
        // Jer danas je to 3, sutra moze biti 10 ili 0

        int numberOfCurrentRecords = webTablesPage.getTableRows().size();
        scrollToElement(webTablesPage.addButton);
        wait.until(ExpectedConditions.elementToBeClickable(webTablesPage.addButton));
        webTablesPage.clickOnAddButton();
        webTablesPage.firstNameInput(firstName);
        webTablesPage.lastNameInput(lastName);
        webTablesPage.emailInput(email);
        webTablesPage.ageInput(age);
        webTablesPage.salaryInput(salary);
        webTablesPage.departmentInput(department);
        webTablesPage.clickOnSubmitButton();

        // Nemojte mesati funkciju .size() kada hvatamo listu
        // i .get() kada trazimo element u listi
        // .size() nije indeksiran broj - u ovom slucaju postoje 3 rekorda i int = 3
        // A novi rekord koji smo dodali jeste indeksiran i on se moze naci preko .get(3)
        String recordRow = webTablesPage.getTableRows().get(numberOfCurrentRecords).getText();
        Assert.assertTrue(recordRow.contains(firstName));
        Assert.assertTrue(recordRow.contains(lastName));
        Assert.assertTrue(recordRow.contains(email));
        Assert.assertTrue(recordRow.contains(age));
        Assert.assertTrue(recordRow.contains(salary));
        Assert.assertTrue(recordRow.contains(department));
    }

    @Test(priority = 2)
    public void addMultipleRecords() throws InterruptedException {
        for (int i = 1; i <= 3; i++) {
            String firstName = excelReader.getStringData("Sheet1", i, 0);
            String lastName = excelReader.getStringData("Sheet1", i, 1);
            String email = excelReader.getStringData("Sheet1", i, 2);
            String age = String.valueOf(excelReader.getStringData("Sheet1", i, 3));
            String salary = String.valueOf(excelReader.getStringData("Sheet1", i, 4));
            String department = excelReader.getStringData("Sheet1", i, 5);

            int numberOfCurrentRecords = webTablesPage.getTableRows().size();
            scrollToElement(webTablesPage.addButton);
            wait.until(ExpectedConditions.elementToBeClickable(webTablesPage.addButton));
            webTablesPage.clickOnAddButton();
            webTablesPage.firstNameInput(firstName);
            webTablesPage.lastNameInput(lastName);
            webTablesPage.emailInput(email);
            webTablesPage.ageInput(age);
            webTablesPage.salaryInput(salary);
            webTablesPage.departmentInput(department);
            webTablesPage.clickOnSubmitButton();

            String recordRow = webTablesPage.getTableRows().get(numberOfCurrentRecords).getText();
            Assert.assertTrue(recordRow.contains(firstName));
            Assert.assertTrue(recordRow.contains(lastName));
            Assert.assertTrue(recordRow.contains(email));
            Assert.assertTrue(recordRow.contains(age));
            Assert.assertTrue(recordRow.contains(salary));
            Assert.assertTrue(recordRow.contains(department));
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
