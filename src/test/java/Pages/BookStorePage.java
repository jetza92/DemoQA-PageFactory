package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookStorePage extends BaseTest {

    public BookStorePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Git Pocket Guide")
    public WebElement book1;
    @FindBy(linkText = "Speaking JavaScript")
    public WebElement book2;

    //----------------

    public void selectBook1() {
        book1.click();
    }
    public void selectBook2() {
        book2.click();
    }
}
