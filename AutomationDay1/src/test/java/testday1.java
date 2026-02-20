
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class testday1 {
	private static final int WebElement = 0;

	//wait.until(ExpectedConditions.elementToBeClickable(By.xpath(""))).click();
	public static void main(String[] Args) throws InterruptedException{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    driver.get("https://uat.softcell.store/");
        driver.manage().window().maximize();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'signin[email]']"))).sendKeys("harshalij");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'signin[password]']"))).sendKeys("Softcell@123"); 
        WebElement emaildd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='signin[domain]']")));
        Select email = new Select(emaildd);
        email.selectByIndex(1);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']"))).click();
       

  		
        //wait.until(ExpectedConditions.elementToBeClickable(By.xpath(""))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='serach_header']"))).click();
        String productName = "iPhone XR 128GB Coral";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id = 'searchContent']"))).sendKeys(productName);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"search_content\"]/div/div/div/div/div[2]/form/div/div[2]/ul/li"))).click();
        //String Accesories = "EarPod with 3.5mm Headphone Plug ₹ 1,800";
        Thread.sleep(1000);
        //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'productdata[accessory_id][audioaccessories]']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Buy now']"))).click();
     
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='msform']/div[1]/fieldset[1]/input"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='msform']/div[1]/fieldset[2]/div/ul/li[3]/input"))).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'HDFC')]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='hdfcbank']/div/div[1]/div/div[2]/div[2]/button"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='CardNumber']"))).sendKeys("4012001037141112");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='CardExpiryDate']"))).sendKeys("12/24");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type = 'password']"))).sendKeys("123");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='CardHolderName']"))).sendKeys("Harshali Jambhale");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='CardPayNow']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div/button[1]"))).click();

        
    
	}
	

	
	
}


