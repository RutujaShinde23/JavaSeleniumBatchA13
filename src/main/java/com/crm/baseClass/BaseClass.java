package com.crm.baseClass;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFromProperties;
import com.crm.pom.HomePagePom;
import com.crm.pom.LoginPom;

public class BaseClass {
	
	public static WebDriver driver;
	public static WebDriverWait wait;

    @BeforeClass
    public static void preCondition() {

        String browser = "chrome";

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } 
        else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        
        String actUrl = driver.getCurrentUrl();

        assertEquals(actUrl, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login","You are not enetered Login page");
    }

    @BeforeMethod
    public static void login() throws IOException {
        String username = ReadFromProperties.readProperties("username");
        String password = ReadFromProperties.readProperties("password");
        LoginPom log = new LoginPom(driver);
        log.username().sendKeys(username);
        log.password().sendKeys(password);
        log.loginButton().click();

        System.out.println("Login is successfully");
        
    }

    @AfterMethod
    public static void logout(){
    	
        HomePagePom home = new  HomePagePom(driver);
        home.profileIcon().click();
        home.logout().click();
        System.out.println("Logout successfully");
    }
    
    @AfterClass
    public static void postConditions() {
        driver.quit();
    }

}
