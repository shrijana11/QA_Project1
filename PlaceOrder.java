package TestCases;
import BasePageObject.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PlaceOrder {
    WebDriver driver;
    @BeforeTest
    public void Setup() {
        System.setProperty("webdriver.chrome.driver", "src/test/ChromeDriver/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://chennaiangadi.com"); }
    @Test
    public void OrderDetailsPage(){
        Base baseobject = new Base(driver);
        baseobject.setAccountIcon();
        baseobject.setLoginEmail("testingtesting@gmail.com");
        baseobject.setLoginPassword("TestTest@123");
        baseobject.setLoginButton();
        baseobject.setAddtocart();
        baseobject.setAddtocart1();
        baseobject.setMyCartButton();
        //baseobject.setContinueShoppingBtn();
        baseobject.setCheckoutBtn();
        baseobject.setCheckoutContinueLink();
    //Billing Details
        baseobject.setAddressField("Nepal");
        baseobject.setCityfield("Kathmandu");
        baseobject.setStateField("Bagmati");
        baseobject.setPostcodeField("44600");
        baseobject.setLandmarkField("Testing");
        baseobject.setSameBillingAndShippingCheckbox();
        baseobject.clickPlaceOrder();
        baseobject.clickcontinueOrder();
        baseobject.clickCOD();
        baseobject.clickConfirmOrderBtn();
/*
        baseobject.clickonlinePayment();
        baseobject.clickProceedToPay();
        baseobject.clickcreditcardselection();
        baseobject.setEnterCardNum("1234 1234 1234 1234 123");
        baseobject.setEnterCardExpiryMonth("04");
        baseobject.setEnterCardExpiryYear("26");
        baseobject.setCardCVV("123"); */
//Order Histroy
      //  baseobject.clickOrderHistory();
    }


}

