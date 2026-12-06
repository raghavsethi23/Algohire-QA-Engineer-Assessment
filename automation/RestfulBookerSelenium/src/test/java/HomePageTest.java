
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest {

    @Test
    public void verifyHomePageTitle() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://automationintesting.online/");

            String title = driver.getTitle();
            System.out.println("Page Title: " + title);

            Assert.assertFalse(title.isEmpty());

        } finally {
            driver.quit();
        }
    }

    @Test
    public void verifyHomePageUrl() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://automationintesting.online/");

            String actualUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + actualUrl);

            Assert.assertTrue(
                    actualUrl.contains("automationintesting.online")
            );

        } finally {
            driver.quit();
        }
    }

    @Test
    public void verifyRoomsSection() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://automationintesting.online/");

            WebElement rooms = driver.findElement(
                    By.id("rooms")
            );

            Assert.assertTrue(
                    rooms.isDisplayed(),
                    "Rooms section should be visible"
            );

            System.out.println("Rooms section is visible");

        } finally {
            driver.quit();
        }
    }
}
