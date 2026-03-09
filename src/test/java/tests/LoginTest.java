package tests;
import java.io.IOException;
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
 

import utilities.XMLReader;
public class LoginTest {
	
  
    @DataProvider(name="xmlData")
    public Object[][] getData() throws Exception {
        return XMLReader.getLoginData();
    }
    @Test(dataProvider="xmlData")
    public void loginTest(String username,String password) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://pp.jioblackrockamc.com");
   

		  driver.findElement(By.xpath("//input[@id='login_user']")).sendKeys(username);
	       driver.findElement(By.xpath("//input[@id='login_password']")).sendKeys(password);
	       driver.findElement(By.xpath("//button[@id='login_submitBtn']")).click();
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean loginResult ;
        try {
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Invalid credentials']")));
        	loginResult= false;
		} catch (Exception e) {
			// TODO: handle exception
			loginResult= true;
		}
        if(loginResult) {
           System.out.println("Login pass");                   }
        else {
            System.out.println("Login fail");
        }
        driver.quit();
 
        }
 
}