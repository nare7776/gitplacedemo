package seleauto;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class samplegmail {
    public static void main(String[] args) throws InterruptedException {
        // Set path for ChromeDriver
       

        // Initialize Chrome WebDriver
    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--incognito");
    	WebDriver driver = new ChromeDriver(options);

       
            // Open Gmail sign-in page
            driver.get("https://accounts.google.com/signin");
            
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

            // Wait for login to complete
            Thread.sleep(3000); // Adjust the wait time as needed

            // After sign-in, check if it landed on Gmail inbox
            System.out.println("Login successful, current URL: " + driver.getCurrentUrl());
        }
    }

