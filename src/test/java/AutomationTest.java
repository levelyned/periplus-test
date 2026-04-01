import com.levelyned.GooglePage;
import com.levelyned.PeriplusPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class AutomationTest {

    private WebDriver webDriver;

    private GooglePage googlePage;
    private PeriplusPage periplusPage;

    @BeforeMethod
    public void before() {
        webDriver = new ChromeDriver();

        webDriver.get("https://www.google.com");

        googlePage = new GooglePage(webDriver);
        periplusPage = new PeriplusPage(webDriver);
    }

    @Test
    public void loginFailed() throws InterruptedException {
        //Enter Periplus
        googlePage.openPeriplus();

        //Sign In
        periplusPage.clickSignIn();
        periplusPage.wrongCredentials();
        Assert.assertTrue(periplusPage.isLoginFailed());

    }

    @Test
    public void loginSucceed() throws InterruptedException {
        // Enter Periplus
        googlePage.openPeriplus();

        // Sign In
        periplusPage.clickSignIn();
        periplusPage.correctCredentials();

        Assert.assertTrue(periplusPage.isLoginSuccess());
    }

    @Test
    public void addToCartTest() throws InterruptedException {
        googlePage.openPeriplus();
        periplusPage.login();
        periplusPage.backToHome();

        // Check cart before adding
        int before = periplusPage.getCartCount();
        System.out.println(before);

        // Add items to cart
        periplusPage.addToCart();

        // Check cart after adding
        int after = periplusPage.getCartCount();
        System.out.println(after);

        Assert.assertTrue(after > before, "Cart value didn't change");
    }

    @AfterMethod
    public void after() {
        webDriver.quit();
    }

}
