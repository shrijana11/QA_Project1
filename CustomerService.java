package TestCases;
import BasePageObject.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CustomerService {
    WebDriver driver;
    @BeforeTest
    public void Setup() {
        System.setProperty("webdriver.chrome.driver", "src/test/ChromeDriver/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://chennaiangadi.com"); }
    @Test
    public void ProfileEdit(){
        Base baseobject = new Base(driver);
        baseobject.AccountBtnClick();
        baseobject.setRegisterName("Shrijana Baniya");
        baseobject.setRegisterEmail("shrijana@gmail.com");
        baseobject.setRegisterNumber("9700000000");
        baseobject.setAddressArea("Nepal");
        baseobject.setLandmarkArea("ddewe");
        baseobject.setStateArea("test");
        baseobject.setCityArea("test");
        baseobject.setPincodeArea("1234");
    }

    @Test
    public void ContactUs(){
        Base baseobject = new Base(driver);
        baseobject.clickContactUsBtn();
        baseobject.setContactUs_Name("Shrijana Baniya");
        baseobject.setContactUs_Email("shrijana@gmail.com");
        baseobject.setContactUs_Number("9700000000");
        baseobject.setContactUs_Message("This is Shrijana Baniya practing this website for automation testing. Thank you!!!");
        baseobject.setContactUs_SubmitForm();
    }
    @Test
    public void BasicInformation(){
        Base baseobject = new Base(driver);
        baseobject.clickPrivacyPolicy();
      //  baseobject.clickTermsCondition();
       // baseobject.clickAboutUs();
        baseobject.clickFacebookLink();
    }
}
