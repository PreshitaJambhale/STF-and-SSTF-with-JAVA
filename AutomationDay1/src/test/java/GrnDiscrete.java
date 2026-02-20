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
public class GrnDiscrete {
	
	public static  WebDriver driver;
	public static WebDriverWait wait;
	private static Object SbuName;
	public static JavascriptExecutor js;
	
	public static void main(String[] args) {
	      WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	        js = (JavascriptExecutor) driver;
	        driver.get("https://ops2uat.softcell.in/grn/create-grn.html");
	        driver.manage().window().maximize();
	        
	        //LOGIN//
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='username']"))).sendKeys("admin");
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='password']"))).sendKeys("test");      
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Log in']"))).click();
	       
	        //SELECTION//
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = \"grn[search][po_number]\"]"))).sendKeys("STG-PO-2025-1362");
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[1]/div[2]/div[6]/input"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[2]/div/table/tbody/tr[1]/td[1]/label"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Create GRN']"))).click();
	        
	        //GRN//

	        WebElement Monthdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'grn[is_previous_month]']")));
	        Select Month = new Select(Monthdd);
	        Month.selectByIndex(1);
	        
	        WebElement BillingSupplierNamedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'grn[billing_supplier_id]']")));
	        Select BillingSupplierName = new Select(BillingSupplierNamedd);
	        BillingSupplierName.selectByIndex(1);
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"raise_grn\"]/div/div[4]/div/div/div/div/div/label[1]/div"))).click();
	                                                                      
	        
	        //GRN PRODUCTS//
	        
	        //wait.until(ExpectedConditions.elementToBeClickable(By.xpath(""))).click();
	        System.out.println("10");
	       
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='cursor'])[1]"))).click();
	        String type = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\'raise_grn\']/div/div[5]/div/div/div[2]/div/table/tbody/tr[1]/td[12]"))).getText();
	        System.out.println(type);
	        
	        if (type.equals("Serial No.")){
	        	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\'no_serial\']"))).click();
	        	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'][normalize-space()='Ok'])[1]"))).click();
	        }
	        else if (type.equals("Product Licences.")){
	        	WebElement PDTypedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//select[@id='ltype'])[1]")));
	        	Select PDType = new Select(PDTypedd);
	        	PDType.selectByIndex(0);
	        	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='btn btn-danger']"))).click();	
	        		
	        }
	        else {
	        	WebElement TimeCycledd = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#sb_104594 > div.modal-dialog.modal-lg > div > div.modal-body > table > tbody > tr > td:nth-child(4) > select")));
	        	Select TimeCycle = new Select(TimeCycledd);
	        	TimeCycle.selectByIndex(0);
	        }
	        System.out.println("10");
	        
	        
	        //SUPPLIER INVOICE DETAILS//
	      
	        Random random = new Random();
	        int randomNumber = random.nextInt(100000);
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name= 'grn[invoice][1][supplier_invoice_no]']"))).sendKeys("GRN"+randomNumber); 
	   
	       wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='raise_grn']/div/div[7]/div/div/div/div[2]/div[1]/div[2]/input"))).click();
	       new Actions(driver).moveToElement(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[12]/div[1]/div/table/tbody/tr[3]/td[2]")))).click().perform();
	       
	       wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'grn[invoice][1][supplier_invoice_date]']"))).click();
	      
	       wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[12]/div[1]/div/table/tbody/tr[2]/td[6]"))).click();	   
	    		   //customer PO date
	      // js.executeScript("arguments[0].click();" , "body > div:nth-child(14) > div.calendar.first.single.right > div > table > thead > tr:nth-child(1) > th.month > select.monthselect");
	      // System.out.println("10");
	       /*
	     	 WebElement monthdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[13]/div[1]/div/table/thead/tr[1]/th[2]/select[1]")));
	     	 Select month = new Select(monthdd);
	     	 String monthToBeSelected = "Jun";
	     	 month.selectByVisibleText(monthToBeSelected);
	     	  
	     	 WebElement yeardd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[6]/div[1]/div/table/thead/tr[1]/th[2]/select[2]")));
	     	 Select year = new Select(yeardd);
	     	 String yearToBeSelected = "2024";
	     	 year.selectByVisibleText(yearToBeSelected);
	     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[6]/div[1]/div/table/tbody/tr[1]/td[4]"))).click();
	      */
	       
	    // Locate the file input element
	       WebElement uploadElement = driver.findElement(By.xpath("//input[@name='invoice_scan_copy_1']"));

	       // Provide the absolute file path
	       uploadElement.sendKeys("C:\\Users\\Harshali Jambhale\\Downloads\\softcell pic.png");
	       
	       wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"product_detail_table_1\"]/tbody/tr[1]/td[1]/label/div"))).click();
	       	
	       WebElement TDSdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"product_detail_table_1\"]/tbody/tr[1]/td[15]/select")));
	        Select TDS = new Select(TDSdd);
	        TDS.selectByIndex(1);
	       
	        WebElement TDSFdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"product_detail_table_1\"]/tbody/tr[4]/td[9]/select")));
	        Select TDSF = new Select(TDSFdd);
	        TDSF.selectByIndex(1);
	        
	      
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"product_detail_table_1\"]/tbody/tr[4]/td[5]/input"))).sendKeys("100");
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"raise_grn\"]/div/div[7]/div/div/div/div[2]/div[7]/div[1]/div[2]/div[1]/table/tbody/tr[1]/td[4]/input"))).sendKeys("10");
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"raise_grn\"]/div/div[7]/div/div/div/div[2]/div[7]/div[1]/div[2]/div[2]/center/button[2]"))).click();
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#raise_grn > div > div.form-group > center > button.btn.btn-success"))).click();
	      
	        
	        
}
}
