package com.levelyned;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class PeriplusPage {

    private WebDriver webDriver;

    private final By signInButton = By.className("nav-button-em");
    private final By emailField = By.xpath("//input[@name='email']");
    private final By passwordField = By.xpath("//input[@id='ps']");
    private final By loginButton = By.xpath("//input[@id='button-login']");
    private final By home = By.xpath("//a[@href='https://www.periplus.com/']");
    private final By newReleases = By.xpath("//ul[contains(@class, 'main-menu')]//a[normalize-space()='New Releases']");
    private final By firstProduct = By.xpath("(//div[contains(@class, 'product-content')]//a)[1]");
    private final By buttonAdd = By.xpath("//button[contains(@class, 'btn-product-plus')]");
    private final By buttonMinus = By.xpath("//button[contains(@class, 'btn-product-minus')]");
    private final By buttonCart = By.xpath("//button[contains(@class, 'btn-add-to-cart')]");
    private final By cartCount = By.xpath("//span[@id='cart_total']");
    private final By warningFlag = By.className("warning");

    public PeriplusPage (WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public void clickSignIn () throws InterruptedException {
        webDriver.findElement(signInButton).click();
        Thread.sleep(2000);
    }

    public void wrongCredentials () throws InterruptedException {
        // Wrong Password
        webDriver.findElement(emailField).sendKeys("evelynangelica2510@gmail.com");
        webDriver.findElement(passwordField).sendKeys("Minho2510+");
        webDriver.findElement(loginButton).click();
        Thread.sleep(2000);

        // Wrong Email
        webDriver.findElement(emailField).sendKeys("bundlerei@gmail.com");
        webDriver.findElement(passwordField).sendKeys("Minho0110+");
        webDriver.findElement(loginButton).click();
        Thread.sleep(2000);
    }

    public void correctCredentials () throws InterruptedException {
        webDriver.findElement(emailField).sendKeys("evelynangelica2510@gmail.com");
        webDriver.findElement(passwordField).sendKeys("Minho0110+");
        webDriver.findElement(loginButton).click();
        Thread.sleep(2000);
    }

    public boolean isLoginSuccess () {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.urlContains("Your-Account"));
    }

    public boolean isLoginFailed () {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(warningFlag)).isDisplayed();
    }

    public void login () throws InterruptedException {
        webDriver.get("https://periplus.com/account/Login");
        correctCredentials();
    }

    public void backToHome () throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));
        wait.until(ExpectedConditions.elementToBeClickable(home)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));
        wait.until(ExpectedConditions.elementToBeClickable(newReleases)).click();
        Thread.sleep(2000);
    }

    public void addToCart () throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));

        // Choose the first product
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));

        // Add item quantity
        wait.until(ExpectedConditions.elementToBeClickable(buttonAdd)).click();
        Thread.sleep(2000);

        // Add to cart
        wait.until(ExpectedConditions.elementToBeClickable(buttonCart)).click();
        Thread.sleep(2000);
    }

    public int getCartCount () {
        return Integer.parseInt(webDriver.findElement(cartCount).getText());
    }

}
