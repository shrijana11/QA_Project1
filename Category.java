package TestCases;
import BasePageObject.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Category {
    WebDriver driver;
    @BeforeTest
    public void Setup() {
        System.setProperty("webdriver.chrome.driver", "src/test/ChromeDriver/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://chennaiangadi.com"); }
    @Test
    public void CategorySelectionOFSweetandSnacks(){
        Base baseobject = new Base(driver);
        baseobject.clickCategoryArea();
        baseobject.clickSweetandSnacks();
        baseobject.ClickSelectItemtoCart();
        baseobject.setMyCartButton();
        baseobject.setCheckoutBtn(); }
    @Test
    public void CategorySelectionOFSpices(){
        Base baseobject = new Base(driver);
        baseobject.clickCategoryArea();
        baseobject.clickSpices();
        baseobject.clickaaijwain();
        baseobject.clickoutOfStockBtn(); }
}
