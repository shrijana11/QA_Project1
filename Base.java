package BasePageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.awt.font.NumericShaper;
import java.time.Duration;

public class Base {
    WebDriver driver;
    public Base(WebDriver driver) {
        this.driver = driver; }
By AccountIcon = By.xpath("/html/body/header/div[2]/div/div/div[2]/div/ul/li[3]/a");
public void setAccountIcon(){
    driver.findElement(AccountIcon).click();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2)); }

//Signup//
By RegisterSection = By.xpath("//*[@id=\"myModal2\"]/div/div/div/div/div/div/ul/li[2]");
public void setRegisterSection(){
    driver.findElement(RegisterSection).click();
}
By RegisterName = By.xpath("//*[@id=\"name\"]");
public void setRegisterName(String fname){
    driver.findElement(RegisterName).sendKeys(fname);
}
By RegisterEmail = By.xpath("//*[@id=\"email\"]");
public void setRegisterEmail(String email){
    driver.findElement(RegisterEmail).sendKeys(email);
}
By RegisterNumber = By.xpath("//*[@id=\"phone\"]");
public void setRegisterNumber(String number){
    driver.findElement(RegisterNumber).sendKeys(number);
}
By RegisterPassword = By.xpath("//*[@id=\"password\"]");
public void setRegisterPassword(String password){
    driver.findElement(RegisterPassword).sendKeys(password);
}
By SignupButton = By.xpath("//*[@id=\"sign_up\"]");
public void setSignupButton(){
    driver.findElement(SignupButton).click();
}

//Logging In//
By LoginEmail = By.xpath("//*[@id=\"useremail\"]");
public void setLoginEmail(String email){
    driver.findElement(LoginEmail).sendKeys(email);
}
By LoginPassword = By.xpath("//*[@id=\"userpassword\"]");
public void setLoginPassword(String password) {
    driver.findElement(LoginPassword).sendKeys(password);
}
By LoginButton = By.xpath("//*[@id=\"login\"]");
public void setLoginButton(){
    driver.findElement(LoginButton).click(); }
//Adding items to cart//
    //Place order//
    By addtocart = By.xpath("/html/body/div[3]/div/div/div/div/div[2]/div[1]/div/div[1]/div/div[2]/div[2]/ul/li[2]/a");
    public void setAddtocart() {
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal.fade.in")));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".modal.fade.in")));
            driver.findElement(addtocart).click(); }
    By addtocart1 = By.xpath("/html/body/div[3]/div/div/div/div/div[2]/div[1]/div/div[3]/div/div[2]/div[2]/ul/li[2]/a");
    public void setAddtocart1(){
        driver.findElement(addtocart1).click(); }
    By MyCartButton = By.xpath("//*[@id=\"sticky-header\"]/div/div/div[2]/div/ul/li[3]");
    public void setMyCartButton (){
        driver.findElement(MyCartButton).click(); }
    By ContinueShoppingBtn = By.xpath("/html/body/div[3]/div/div/div[2]/div[3]/div[1]/a");
    public void setContinueShoppingBtn(){
        driver.findElement(ContinueShoppingBtn).click(); }
    By CheckoutBtn = By.xpath("/html/body/div[3]/div/div/div[2]/div[3]/div[2]/a");
    public void setCheckoutBtn(){
        driver.findElement(CheckoutBtn).click(); }
    //Already Login Option//
    By AlreadyLogin_Checkbox = By.xpath("/html/body/div[3]/div/div[1]/div/div/div[1]/div/div/div/div/div[2]/label/input");
    public void clickAlreadyLogin_Checkbox(){
        driver.findElement(AlreadyLogin_Checkbox).click(); }
    By login_email = By.xpath("//*[@id=\"cuseremail\"]");
    public void setLogin_email(String loginEmail){
        driver.findElement(login_email).sendKeys(loginEmail);}
    By login_password = By.xpath("//*[@id=\"cuserpassword\"]");
    public void setLogin_password(String loginPassword){
        driver.findElement(login_password).sendKeys(loginPassword);}
    By login_Button = By.xpath("//*[@id=\"clogin\"]");
    public void setLogin_Button(){
        driver.findElement(login_Button).click();
    }

    By checkoutContinueLink = By.xpath("/html/body/div[3]/div/div[1]/div/div/div[1]/div/div/form/p[2]/a");
    public void setCheckoutContinueLink(){
        driver.findElement(checkoutContinueLink).click();}
    //Billing Details//
    By AddressField = By.xpath("//*[@id=\"cusaddress\"]");
    public void setAddressField(String addressfield) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.findElement(AddressField).sendKeys(addressfield); }
    By Cityfield = By.xpath("//*[@id=\"cuscity\"]");
    public void setCityfield(String cityfield){
        driver.findElement(Cityfield).sendKeys(cityfield); }
    By StateField = By.xpath("//*[@id=\"cusstate\"]");
    public void setStateField(String statefield){
        driver.findElement(StateField).sendKeys(statefield); }
    By PostcodeField= By.xpath("//*[@id=\"cuspincode\"]");
    public void setPostcodeField(String postcodefield){
        driver.findElement(PostcodeField).sendKeys(postcodefield); }
    By LandmarkField = By.xpath("//*[@id=\"cuslandmark\"]");
    public void setLandmarkField(String landmarkfield){
        driver.findElement(LandmarkField).sendKeys(landmarkfield); }
    By sameBillingAndShippingCheckbox = By.xpath("//*[@id=\"shippingtoo\"]");
    public void setSameBillingAndShippingCheckbox(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.findElement(sameBillingAndShippingCheckbox).click(); }
    By placeOrderButton = By.xpath("//*[@id=\"ae-pro-chkout\"]");
    public void clickPlaceOrder(){
        driver.findElement(placeOrderButton).click(); }
    By ContinueOrder = By.xpath("/html/body/div[3]/div/div[3]/div/div/a");
    public void clickcontinueOrder(){
        driver.findElement(ContinueOrder).click(); }
    //COD//
    By cashOnDelivery = By.xpath("//*[@id=\"paymentInformation\"]/div/div[1]/div/div/div/div[2]/label/input");
    public void clickCOD(){
        driver.findElement(cashOnDelivery).click(); }
    By ConfirmOrderBtn = By.xpath("//*[@id=\"fk-pro-chkout\"]");
    public void clickConfirmOrderBtn(){
        driver.findElement(ConfirmOrderBtn).click(); }
    //Online Payment//
    /* By onlinePayment = By.xpath("//*[@id=\"paymentInformation\"]/div/div[1]/div/div/div/div[1]/label/input");
    public void clickonlinePayment(){
        driver.findElement(onlinePayment).click(); }
    By creditCardSelection = By.xpath("/html/body/div[3]/div[2]/div/div/div/div/div[2]/div/div/div/div[2]/div/div/div/div/div[2]/div/div[1]/ul/li[1]");
    public void clickcreditcardselection(){
        driver.findElement(creditCardSelection).click(); }
    By proceedToPay = By.xpath("//*[@id=\"paymentInformation\"]/div/div[2]/a");
    public void clickProceedToPay (){
        driver.findElement(proceedToPay).click(); }
    //CreditCard Info

    By enterCardNum = By.id("card-number");
    public void setEnterCardNum(String cardNum) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Switch to iframe if present
        switchToPaymentIframe();
        WebElement cardNumberField = wait.until(ExpectedConditions.visibilityOfElementLocated(enterCardNum));
        cardNumberField.sendKeys(cardNum);
        driver.switchTo().defaultContent();
        driver.findElement(enterCardNum).sendKeys(cardNum); }
    By enterCardExpiryMonth = By.xpath("//*[@id=\"card-expiry-month\"]");
    public void setEnterCardExpiryMonth(String ExpiryMonth){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        switchToPaymentIframe();
        WebElement monthField = wait.until(ExpectedConditions.visibilityOfElementLocated(enterCardExpiryMonth));
        monthField.sendKeys(ExpiryMonth);
        driver.switchTo().defaultContent();
        driver.findElement(enterCardExpiryMonth).sendKeys(ExpiryMonth); }
    By enterCardExpiryYear = By.xpath("//*[@id=\"card-expiry-year\"]");
    public void setEnterCardExpiryYear(String ExpiryYear){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        switchToPaymentIframe();
        WebElement yearField = wait.until(ExpectedConditions.visibilityOfElementLocated(enterCardExpiryYear));
        yearField.sendKeys(ExpiryYear);
        driver.switchTo().defaultContent();
        driver.findElement(enterCardExpiryYear).sendKeys(ExpiryYear); }
    By enterCardCVV = By.xpath("//*[@id=\"card-cvv\"]");
    public void setCardCVV(String CVV) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        switchToPaymentIframe();
        WebElement cvvField = wait.until(ExpectedConditions.visibilityOfElementLocated(enterCardCVV));
        cvvField.sendKeys(CVV);
        driver.switchTo().defaultContent();
        driver.findElement(enterCardCVV).sendKeys(CVV);
    }
    public void switchToPaymentIframe() {
        try {
            // wait for iframe to appear (adjust selector if needed)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("iframe")));
            driver.switchTo().frame(iframe);
        } catch (Exception e) {
            System.out.println("No iframe found, continuing on main page...");
        }
    } */

    //Category Selection//
    By CategoryArea = By.xpath("//*[@id=\"sticky-header\"]/div/div/div[1]/div");
    public void clickCategoryArea(){
        driver.findElement(CategoryArea).click(); }
    //Sweet and Snacks//
    By SweetandSnacksOption = By.xpath("//*[@id=\"sticky-header\"]/div/div/div[1]/div/div/nav/ul/li[1]");
    public void clickSweetandSnacks(){
        driver.findElement(SweetandSnacksOption).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));}
    By selectItemtoCart = By.xpath("/html/body/div[2]/div/div/div/div[3]/div[2]/div[2]/div[2]/ul/li[2]");
    public void ClickSelectItemtoCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(selectItemtoCart));
        item.click();}
//Spices//
    By SpicesOption = By.xpath("//*[@id=\"sticky-header\"]/div/div/div[1]/div/div/nav/ul/li[13]/a");
    public void clickSpices(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        driver.findElement(SpicesOption).click(); }
    By aaijwain_option = By.xpath("/html/body/div[2]/div/div/div/div[3]/div[3]/div[2]/div[2]/ul/li[2]/a");
    public void clickaaijwain(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(aaijwain_option));
        item.click();}
    By outOfStockBtn = By.xpath("//*[@id=\"ae-cantaccess-close \"]");
    public void clickoutOfStockBtn(){
        driver.findElement(outOfStockBtn).click(); }

    //ProfileEdit//
    By myAccountBtnClick = By.xpath("/html/body/footer/div[1]/div/div/div[2]/div/div[2]/ul/li[1]/a");
    public void AccountBtnClick(){
        driver.findElement(myAccountBtnClick).click(); }
    By AddressArea = By.xpath("//*[@id=\"address\"]");
    public void setAddressArea(String addressOption){
        driver.findElement(AddressArea).sendKeys(addressOption); }
    By LandmarkArea= By.xpath("//*[@id=\"landmark\"]");
    public void setLandmarkArea(String landmarkArea){
        driver.findElement(LandmarkArea).sendKeys(landmarkArea); }
    By  StateArea = By.xpath("//*[@id=\"state\"]");
    public void setStateArea(String stateArea){
        driver.findElement(StateArea).sendKeys(stateArea); }
    By CityArea = By.xpath("//*[@id=\"city\"]");
    public void setCityArea(String cityArea){
        driver.findElement(CityArea).sendKeys(cityArea); }
    By PincodeArea = By.xpath("//*[@id=\"pincode\"]");
    public void setPincodeArea(String pincodeArea){
        driver.findElement(PincodeArea).sendKeys(pincodeArea); }

    //Contact Us//
    By ContactUs_Btn = By.xpath("/html/body/footer/div[1]/div/div/div[2]/div/div[2]/ul/li[3]/a");
    public void clickContactUsBtn(){
        driver.findElement(ContactUs_Btn).click(); }
    By ContactUs_Name = By.xpath("//*[@id=\"contactform\"]/div[1]/div[1]/div/input");
    public void setContactUs_Name(String contactUsName){
        driver.findElement(ContactUs_Name).sendKeys(contactUsName); }
    By ContactUs_Email = By.xpath("//*[@id=\"contactform\"]/div[1]/div[2]/div/input");
        public void setContactUs_Email(String contactUsEmail){
            driver.findElement(ContactUs_Email).sendKeys(contactUsEmail); }
    By ContactUs_Number= By.xpath("//*[@id=\"contactform\"]/div[1]/div[3]/div/input");
        public void setContactUs_Number(String contactUsNumber){
            driver.findElement(ContactUs_Number).sendKeys(contactUsNumber);}
    By ContactUs_Message = By.xpath("//*[@id=\"contactform\"]/div[2]/textarea");
        public void setContactUs_Message(String contactUsMessage){
            driver.findElement(ContactUs_Message).sendKeys(contactUsMessage); }
    By ContactUs_SubmitForm = By.xpath("//*[@id=\"contactform\"]/div[2]/input");
        public void setContactUs_SubmitForm(){
            driver.findElement(ContactUs_SubmitForm).click();
        }

  //Basic Information//
  By Privacy_Policy = By.xpath("/html/body/footer/div[1]/div/div/div[2]/div/div[2]/ul/li[4]/a");
        public void clickPrivacyPolicy(){
            driver.findElement(Privacy_Policy).click(); }
    By TermsANDCondition = By.xpath("/html/body/footer/div[1]/div/div/div[2]/div/div[2]/ul/li[5]/a");
        public void clickTermsCondition(){
            driver.findElement(TermsANDCondition).click(); }
    By AboutUs = By.xpath("/html/body/footer/div[1]/div/div/div[2]/div/div[2]/ul/li[6]/a");
        public void clickAboutUs(){
            driver.findElement(AboutUs).click(); }
By FacebookLink = By.xpath("/html/body/footer/div[1]/div/div/div[4]/div[1]/div[2]/ul/li[1]");
        public void clickFacebookLink(){
            driver.findElement(FacebookLink).click(); }
    By checkOrderHistory = By.xpath("/html/body/footer/div[1]/div/div/div[2]/div/div[2]/ul/li[2]/a");
        public void clickOrderHistory(){
            driver.findElement(checkOrderHistory).click(); }



}
