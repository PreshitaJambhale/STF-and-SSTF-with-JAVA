package ui;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testng {
	
	public static void main(String[] args) {
		
		System.out.println("login");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	    WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.get("https://ops2uat.softcell.in/stf/");
		driver.manage().window().maximize();
		
	}
	
	@BeforeTest(alwaysRun = true)
	public static void login() {
		System.out.println("login");
	}
	@Test(priority = 2)
	public static void m1() {
		System.out.println("test1");
	}

	@Test(priority = 1)
	public void m2() {
		System.out.println("test2");
	}
	
	@AfterTest
	public static void logout() {
		System.out.println("Logout");
	}
	
}
  