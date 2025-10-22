package seleauto;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeProfileExample {
    public static void main(String[] args) throws InterruptedException {
        // Set the path for the ChromeDriver executable
        
        
        // Create an instance of ChromeOptions
        ChromeOptions options = new ChromeOptions();
        
        // Specify the user data directory (Chrome profile location)
        String profilePath = "C:\\Users\\pinne\\AppData\\Local\\Google\\Chrome\\User Data\\Profile 1";
        
        // Add the argument to use the existing Chrome profile
        options.addArguments("user-data-dir=" + profilePath);
        
        // Optional: If you want to use a specific profile (other than "Default")
        options.addArguments("--profile-directory=Profile 1"); // Example: Profile 1
        
        // Initialize the ChromeDriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);
        
        // Open a website
        driver.get("https://www.google.com");
        
        driver.manage().window().maximize();

        // Enter the email or phone number
        WebElement emailField = driver.findElement(By.id("identifierId"));
        emailField.sendKeys("suribabuallada123@gmail.com");

        // Click the 'Next' button
        WebElement nextButton = driver.findElement(By.id("identifierNext"));
        nextButton.click();

        // Wait for the password field to be present
        Thread.sleep(4000); // Add an explicit wait here for better handling

        // Enter the password
        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.sendKeys("suribabau@123");

        // Click the 'Next' button
        WebElement loginButton = driver.findElement(By.id("passwordNext"));
        loginButton.click();
        
        // Perform any automation task...
        
        // Close the browser
        
    }
}

