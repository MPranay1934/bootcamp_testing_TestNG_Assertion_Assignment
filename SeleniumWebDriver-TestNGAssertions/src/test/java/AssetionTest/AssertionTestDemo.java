package AssetionTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionTestDemo {

    @Test
    public void assertionTest() {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.easemytrip.com/");

        String String1 = "MyAccount";
        String String2 = "My Booking";

        Assert.assertEquals(String1, "MyAccount");

        Assert.assertNotEquals(String1, String2);

        Assert.assertTrue(String1.equals("MyAccount"));

        Assert.assertFalse(String1.equals(String2));

        String value1 = null;
        Assert.assertNull(value1);

        String value2 = "EaseMyTrip";
        Assert.assertNotNull(value2);

        System.out.println("All assertions passed successfully");

        driver.quit();
    }
}