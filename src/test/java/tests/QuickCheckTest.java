package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import utils.DriverFactory;

public class QuickCheckTest {

    @Test
    public void launchBrowserTest() throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
        System.out.println("Page title is: " + driver.getTitle());
        Thread.sleep(3000); // just so you can SEE the browser before it closes
        DriverFactory.quitDriver();
    }
}