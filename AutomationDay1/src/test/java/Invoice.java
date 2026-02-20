import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Invoice {
	public static  WebDriver driver;
	public static WebDriverWait wait;
	private static Object SbuName;
	public static JavascriptExecutor js;
	
	public static void main(String[] args) throws InterruptedException {
	      WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	        js = (JavascriptExecutor) driver;
	        driver.get("https://ops2uat.softcell.in/invoice/create-invoice.html");
	        driver.manage().window().maximize();
	        
	      //LOGIN//
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='username']"))).sendKeys("admin");  //Username
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='password']"))).sendKeys("test");   //Password   
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Log in']"))).click(); //Enter
	        
	        
	        String STFNumber = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[2]/div/table/tbody/tr[1]/td[2]/a"))).getText();
		    System.out.println(STFNumber);
	      //SELECTION//
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'stf[search][stf_number]']"))).sendKeys("MUM-SSTF2-2025-00070"); //STF-SSTF Search field
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[1]/div[2]/div[6]/input"))).click(); //Search Button
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[2]/div/table/tbody/tr/td[1]/label/div"))).click(); //Element Checkbox
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Create Invoice']"))).click(); //Create Invoice
	        
	        //INVOICE DETAILS//
	        WebElement InvoiceTypedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'invoice[invoice_type]']"))); //Invoice type
	        Select InvoiceType = new Select(InvoiceTypedd);
	        String invoiceType = "Local sales";
	        InvoiceType.selectByVisibleText(invoiceType);
	        //Local sales 
	        //Central sales 
	        //SEZ sales under LUT 
	        //SEZ sales with payment of IGST 
	        //SEZ sales with No Exemption 
	        //Export sales under LUT 
	        //Export sales with payment of IGST
	        //Enter Invoice Number Manually
	        
	       // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/form/div/div[3]/div/div/div[2]/div[3]/div/input"))).click(); //Create Invoice
	        //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[11]/div[1]/div/table/tbody/tr[3]/td[1]"))).click(); //Create Invoice
	        
	        //WebElement InvoiceDatedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'invoice[invoice_type]']"))); //Invoice Date
	        //Select InvoiceDate = new Select(InvoiceDatedd);
	        //InvoiceDate.selectByVisibleText("Local sales");
	        
	       
	        WebElement TDSdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/form/div/div[8]/div/div/div[2]/div[1]/table/tbody[1]/tr/td[17]/select"))); //TDS
	        Select TDS = new Select(TDSdd);
	        TDS.selectByIndex(1);
	        
	        
	       // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/form/div/div[8]/div/div/div[2]/div[1]/table/thead/tr/th[1]/label"))).click();//tax apply all checkbox
	       // Thread.sleep(2000);
	       // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"apply-tax\"]/table/tbody/tr/td[1]/button"))).click(); //apply all button
	       // wait.until(ExpectedConditions.elementToBeClickable(By.xpath(" //*[@id=\"show-tax\"]/div/div/div[2]/div[2]/center/button[2]"))).click();  //apply all hidden button
		      
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name = 'invoice[submit]']"))).click();  //save invoice
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[13]/div[2]/div/div/div/div/div[4]/button[1]"))).click();
	        
}
}
