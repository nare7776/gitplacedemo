package seleauto;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GmailLoginWithProfile {

    public static void main(String[] args) {
        // Set up ChromeDriver path
        
        WebDriver driver = new ChromeDriver();

        try {
            // Open Dailyhunt Creator login page
            driver.get("https://dhcreator.dailyhunt.in/");

            // Login process
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.findElement(By.className("nsm7Bb-HzV7m-LgbsSe-bN97Pc-sM5MNb ")).click();
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))); // Update ID as per actual site
            emailField.sendKeys("suribabuallada123@gmail.com");

            WebElement passwordField = driver.findElement(By.id("password")); // Update ID as per actual site
            passwordField.sendKeys("suribabuallada@123");

            WebElement loginButton = driver.findElement(By.id("loginButton")); // Update ID as per actual site
            loginButton.click();

            // Wait for the dashboard to load
            wait.until(ExpectedConditions.urlContains("dashboard"));

            // Navigate to post upload section
            WebElement createPostButton = driver.findElement(By.id("createPost")); // Update with actual locator
            createPostButton.click();

            // Wait for the post creation form to appear
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("postTitle")));

            // Fill in post details
            WebElement titleField = driver.findElement(By.id("postTitle"));
            titleField.sendKeys("Sample Title for Dailyhunt Post");

            WebElement contentField = driver.findElement(By.id("postContent"));
            contentField.sendKeys("This is a sample post content for testing automation.");

            // Upload an image
            WebElement uploadImageButton = driver.findElement(By.id("uploadImage")); // Update with actual locator
            uploadImageButton.sendKeys("/path/to/your/image.jpg");

            // Submit post
            WebElement publishButton = driver.findElement(By.id("publishButton")); // Update ID as per actual site
            publishButton.click();

            // Confirmation message or wait for the dashboard
            wait.until(ExpectedConditions.urlContains("posts"));

            System.out.println("Post uploaded successfully!");

        } catch (Exception e) {
            System.out.println("Automation failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}