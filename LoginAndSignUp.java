package TestCases;

import BasePageObject.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginAndSignUp {
    WebDriver driver;
    @BeforeTest
    public void Setup() {
        System.setProperty("webdriver.chrome.driver", "src/test/ChromeDriver/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://chennaiangadi.com"); }
    @Test
    public void SigningUp() {
        Base baseobject = new Base(driver);
        baseobject.setAccountIcon();
        baseobject.setRegisterSection();
        baseobject.setRegisterName("Shrijana Baniya");
        baseobject.setRegisterEmail("testingtesting@gmail.com");
        baseobject.setRegisterNumber("9700000000");
        baseobject.setRegisterPassword("TestTest@123");
        baseobject.setSignupButton();
    }
    @Test
    public void LoggingIn() {
        Base baseobject = new Base(driver);
        baseobject.setAccountIcon();
        baseobject.setLoginEmail("testingtesting@gmail.com");
        baseobject.setLoginPassword("TestTest@123");
        baseobject.setLoginButton();
    }
}


