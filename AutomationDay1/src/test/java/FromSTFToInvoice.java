

public class FromSTFToInvoice {
	
	public static  WebDriver driver;
	public static WebDriverWait wait;
	private static Object SbuName;
	public static JavascriptExecutor js;
	
	public static void main(String[] args) throws Exception {
			
		        WebDriverManager.chromedriver().setup();
		        driver = new ChromeDriver();
		        wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		        js = (JavascriptExecutor) driver;
		       
		    

		        driver.get("https://ops2uat.softcell.in/stf/");
		        driver.manage().window().maximize();
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='username']"))).sendKeys("admin");
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='password']"))).sendKeys("test");      
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Log in']"))).click();
		     
		 
		        
		        Thread.sleep(2000);
		        stfCreate();
		        stfApprove();
		        Thread.sleep(5000);
		        driver.navigate().refresh();
		        POCreate();
		        Thread.sleep(2000);
		        driver.navigate().refresh();
		       
		       	GrnCreate();
		       	Thread.sleep(2000);
		       	InvoiceCreation();
		    	driver.close();
	}
		     
		    public static void stfCreate() throws InterruptedException {
		    	//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")))
		    	 //WebElement dde = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")));
		    	// Select dd = new Select(dde);
		    	// dd.selectByVisibleText("");
		    	
		    										//STF CREATE PAGE //
		    	
		    	   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='STF/SSTF']"))).click();
		           wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("body > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(5) > div:nth-child(1) > ul:nth-child(1) > li:nth-child(1) > ul:nth-child(2) > li:nth-child(1) > a:nth-child(1)"))).click();
		           wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/stf/create.html']"))).click();
		    	
		           								//BASIC INFO
		           
		    	WebElement IaIssdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'stf[basic][iam_iss]']")));
		    	Select IaIss = new Select(IaIssdd);
		    	IaIss.selectByVisibleText("Chandra Shekar");
		    	
		    	WebElement SalesSpecialistdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'stf[basic][sales_specialist]']")));
		    	Select SalesSpecialist = new Select(SalesSpecialistdd);
		    	SalesSpecialist.selectByVisibleText("Rahul Ursekar");
		    	
		    	WebElement TechRoledd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'stf[basic][tech_role]']")));
		    	Select TechRole = new Select(TechRoledd);
		    	TechRole.selectByVisibleText("Rini Shrivastava");
		    	
		    	WebElement OtherSalesdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'stf[basic][other_sales]']")));
		    	Select OtherSales = new Select(OtherSalesdd);
		    	OtherSales.selectByVisibleText("Sai Gopal");
		    	 
		    	 WebElement StfTypedd = driver.findElement(By.xpath("//select[@name='stf[basic][stf_type]']"));
		    	 Select StfType = new Select(StfTypedd);
		    	 StfType.selectByIndex(0);
		    	
		    	 WebElement regularizationdd = driver.findElement(By.xpath("//select[@name = 'stf[basic][is_regularization]']"));
		    	 Select regularization = new Select(regularizationdd);
		    	 regularization.selectByVisibleText("No");
		    	 
		    	 											//CUSTOMER INFORMATION//
		    	 
		    	 WebElement branchdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'stf[customer][branch]']")));
		     	 Select branch = new Select(branchdd);
		     	 branch.selectByVisibleText("Mumbai");
		    	 
		    	 WebElement CustomerNamedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'stf[customer][id]']"))); 
		     	 Select CustomerName = new Select(CustomerNamedd);
		     	 String CustomerNameIS = "";
		     	 //CustomerName.selectByVisibleText(CustomerNameIS);
		     	 CustomerName.selectByIndex(2);
		     	 //CustomerName.selectByValue("1c25d037-d3eb-8977-5fec4557f2c2");
		    	 
		    	 WebElement programTypedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[basic][program_type]']")));
		     	 Select programType = new Select(programTypedd);
		     	 programType.selectByIndex(1);
		     	 
		     	 Random random = new Random();
		     	 int randomNumber = random.nextInt(100000);
		     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Customer PO No']"))).sendKeys("automated-test_new_GB2"+ "-" + randomNumber);
		     	 
		    	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='stf[customer][date_po]']"))).click();//customer PO date
		     	 WebElement monthdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[6]/div[1]/div/table/thead/tr[1]/th[2]/select[1]")));
		     	 Select month = new Select(monthdd);
		     	 String monthToBeSelected = "May";   
		     	 month.selectByVisibleText(monthToBeSelected);
		     	  
		     	 WebElement yeardd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[6]/div[1]/div/table/thead/tr[1]/th[2]/select[2]")));
		     	 Select year = new Select(yeardd);
		     	 String yearToBeSelected = "2024";
		     	 year.selectByVisibleText(yearToBeSelected);
		     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[6]/div[1]/div/table/tbody/tr[1]/td[4]"))).click();
		     	 
		     	 
		    	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='stf[customer][date_po_receive]']"))).click();//PO receive Date
		    	 WebElement monthdd2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[7]/div[1]/div/table/thead/tr[1]/th[2]/select[1]")));
		     	 Select month2 = new Select(monthdd2);
		     	 String monthToBeSelected2 = "May";
		     	 month2.selectByVisibleText(monthToBeSelected2);
		     	
		     	 WebElement yeardd3 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[7]/div[1]/div/table/thead/tr[1]/th[2]/select[2]")));
		     	 Select year3 = new Select(yeardd3);
		     	 String yearToBeSelected3 = "2024";
		     	 year3.selectByVisibleText(yearToBeSelected3);
		     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[7]/div[1]/div/table/tbody/tr[1]/td[4]"))).click();
		    	 												
		     	 												//CUSTOMER DETAILS//
		    	 
		    	 WebElement customer1dd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[contacts][po_placed][1][id]']")));
		     	 Select customer1 = new Select(customer1dd);
		     	 customer1.selectByIndex(2);
		     	
		    	 WebElement customer2dd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[contacts][po_info][1][id]']")));
		      	 Select customer2 = new Select(customer2dd);
		      	 customer2.selectByIndex(2);
		    	 
		    	 WebElement customer3dd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[contacts][po_delivery][1][id]']")));
		      	 Select customer3 = new Select(customer3dd);
		      	 customer3.selectByIndex(2);
		    	 
		    	 WebElement customer4dd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[contacts][po_followup][1][id]']")));
		      	 Select customer4 = new Select(customer4dd);
		      	 customer4.selectByIndex(2);
	
	                                                                 //ADDRESS//
		      	 
		      	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='form-group']//div[2]//label[2]"))).click();
		      	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//body[1]/div[2]/div[1]/div[3]/div[1]/form[1]/div[2]/div[7]/div[1]/div[2]/div[1]/div[3]/label[2]/div[1]"))).click();
		    	 
		    	 												//PRODUCT DETAILS//
		    	 
		      	 	WebElement SBUdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[product][1][sbu_id]']")));
		     	 	Select SBU = new Select(SBUdd);
		     	 	String SbuName = "Agile";
		     	 	SBU.selectByVisibleText(SbuName);
		    	 
		     	 	WebElement principledd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[product][1][principal_id]']")));
		     	 	Select principle = new Select(principledd);
		     	 	principle.selectByVisibleText("VERITAS");
		     	 	
		     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='stf[product][1][name]']"))).click();
		     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = \"query\"]"))).sendKeys("3 Onsite engineer for 3 days");
		     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Search!']"))).click();
		    	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"popup\"]/div[2]/div/div[2]/div[2]/table/tbody/tr[1]/td[1]/a"))).click();
		    	 	int quantity = 1;
		    	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='stf[product][1][quantity]']"))).sendKeys(quantity + "");
		    	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='stf[product][1][selling_price]']"))).sendKeys("5505200");
		    	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='stf[product][1][cost_price]']"))).sendKeys("5200");
		    	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='arrow additional-collapse cursor']"))).click();
		    
		    	 ///Subscription//
		    	 /*
		    	 	WebElement productTypedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[product][1][is_discrete]']")));
		     	 	Select productType = new Select(productTypedd);'
		     	 	String ProductTypeName = "Subscription";
		     	 	productType.selectByVisibleText(ProductTypeName);
		     	 	if(ProductTypeName == "Subscription") {
		     	 		WebElement billingCycledd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'stf[product][1][billing_cycle]']")));
		     	 		Select billingCycle = new Select(billingCycledd);  
		     	 		billingCycle.selectByVisibleText("Monthly");
		     	 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'stf[product][1][date_subscription_start]']"))).click();
		     	 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[11]/div[1]/div/table/tbody/tr[5]/td[2]"))).click();
		     	 		String period = "2";
		     	 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'stf[product][1][subscription_period]']"))).sendKeys(period);
		     	 		}
		     	 	else {
		     	 		System.out.println("Error while choosing product type");
		     	 	}
		     	 	
		     	 	*/
		     	 	
		     	 	
		     	      WebElement productTypedd2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[product][1][is_discrete]']")));
			     	 	Select productType2 = new Select(productTypedd2);
			     	 	String ProductTypeName2 = "Non-Discrete";
			     	 	productType2.selectByVisibleText(ProductTypeName2);
			      	
			      WebElement orderTypedd2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[product][1][is_renewal]']")));
				      	 Select ordertype2 = new Select(orderTypedd2);
				     	 String OrderTypeName2 = "Renewal";
				     	 ordertype2.selectByVisibleText(OrderTypeName2);
		     	 	
		     	 	
		     	 											//ANNEXURE ATTACHMENTS//
		     	 	WebElement dde = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='stf[customer][po_to_raised_from]']")));
		     	 	Select dd = new Select(dde);
		     	 	dd.selectByVisibleText("Mumbai");
		     	 													//SUBMIT//
		     	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Send for Approval']"))).click();
		     	 	Thread.sleep(30);
		     	 //String windowTitle = driver.getTitle();
		     	 //System.out.println("Title of the new window is: " + windowTitle);

		     	
		    }
		    
		    public static void stfApprove() throws InterruptedException{
		    	
		    	
														//LOGOUT//
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='fa fa-arrow-down']"))).click();
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Log Out']"))).click();
					
					           							//LOGIN//
					if (SbuName == "Apple") {
					wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='username']"))).sendKeys("GSurve");
					}
					else {
					wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='username']"))).sendKeys("sagarssra1");	
					}
						
					wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='password']"))).sendKeys("test");
					wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Log in']"))).click();
					    									
		        
		         											//NAVIGATING TO THE STF//
		    	
		    	
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class = 'form-group table-responsive col-md-12 col-sm-12 col-xs-12']/table/tbody/tr[1]/td/a"))).click();
		        
		    	//wait.until(ExpectedConditions.elementToBeClickable(By.linkText("REF-64426"))).click();											//SWITCHING WINDOW//
		        	Thread.sleep(30);
		     		String windowTitle1 = driver.getTitle();
		     		Set<String> handles = driver.getWindowHandles();
		     		Iterator handle = handles.iterator();
		     
		     		String parentHandle = (String) handle.next();
		     		String childHandle = (String) handle.next();
		     		System.out.println(parentHandle + " " + childHandle);
		     		System.out.println("Title of the new window is: " + windowTitle1);
		 			driver.switchTo().window(childHandle);
		 		
		 													//Scroll to element//
		 			WebElement Element = driver.findElement(By.xpath("//label[@class='control control--radio'][normalize-space()='Inter-state']//div[@class='control__indicator']"));

		        
		 									// Scrolling down the page till the element is found//		
		       // js.executeScript("arguments[0].scrollIntoView();", Element);
		 			Thread.sleep(5000);
		 			js.executeScript("window.scrollBy(0, 1000)", "");
		 		
		 		                                             //APPROVAL PROCESS//
		 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@class='control control--radio'][normalize-space()='Inter-state']//div[@class='control__indicator']"))).click();//TYPE OF PURCHASE
		 		
		 		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Approve']")))
		 		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[normalize-space()='Normal']//div[@class='control__indicator']")))
		 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='purchase[igst]']"))).sendKeys("18" + 18);
		 		
		 		
		 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@class='control control--radio interStateMargin']//div[@class='control__indicator']"))).click();//TYPE OF BILLING
		 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[normalize-space()='Normal']//div[@class='control__indicator']"))).click();//TYPE OF CUSTOMER
		 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='billing[igst]']"))).sendKeys("" + 18);
		 		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Approve']"))).click();
		 			Thread.sleep(200);
		 			driver.switchTo().window(parentHandle);
		 		
		    }
		    public static void POCreate() throws InterruptedException {
		    	//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")))
		    	  String element = driver.findElement(By.xpath("//div[@class = 'form-group table-responsive col-md-12 col-sm-12 col-xs-12']/table/tbody/tr[1]/td[1]")).getText();
		          System.out.println(element);
		        Thread.sleep(1000);
		     
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Supplier PO']"))).click();//sidebar
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/po/create-po.html']"))).click();//po create
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='STF/SSTF No.']"))).sendKeys(element);// stf search
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Search']"))).click();//search
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//tr[@class='headings']//div[@class='control__indicator']"))).click();//select all
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='btn btn-primary source raise-po']"))).click();//create po button
					

					
					WebElement supplierNamedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'po[supplier][id]']")));//supplier name
			    	Select supplierName = new Select(supplierNamedd);
			    	supplierName.selectByIndex(1);
					
			    	WebElement attentiondd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'po[supplier_contacts][id]']")));//attention
			    	Select attention = new Select(attentiondd);
			    	attention.selectByIndex(1);  	
			    
			    	
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='apply-to-all']//label[@class='control control--radio'][normalize-space()='No']"))).click();//print customer details NO
			
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='demo-form2']/div/div[5]/div/div/div[2]/div[2]/div[2]/input"))).click();
			    Thread.sleep(1000);
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[9]/div[1]/div/table/tbody/tr[6]/td[7]"))).click();//expected date of delivery date
				//body[1]/div[9]/div[1]/div[1]/table[1]/tbody[1]/tr[3]/td[6]
			    
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='demo-form2']/div/div[5]/div/div/div[2]/div[2]/input"))).click();//expected date of delivery
			    
			    
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='apply-to-all']"))).click();//date apply to all button
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//tr[@class='heading']//div[@class='control__indicator']"))).click();//selecting items
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='17']"))).clear();//clearing IGST value
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Apply Tax Details']"))).click();//apply taxes
		  	
			    	WebElement billToLocationdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'po[delivery][billing_location]']")));
			 	 	Select billToLocation = new Select(billToLocationdd);
			 	 	billToLocation.selectByVisibleText("Mumbai");
			 	 
			 	 	WebElement deliveryLocationdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'po[delivery][shipping_location]']")));
			 	 	Select deliveryLocation = new Select(deliveryLocationdd);
			 	 	deliveryLocation.selectByVisibleText("Mumbai");
			 	 	
			 	 	WebElement deliveryTypedd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'po[delivery][shipping_type]']")));
			 	 	Select deliveryType = new Select(deliveryTypedd);
			 	 	deliveryType.selectByIndex(0);
			 	 	
			 	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Credit days by supplier']"))).sendKeys("180");//credit days
			 	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@placeholder='Enter playment terms associated with supplier']"))).sendKeys("automated test");//payment terms
			 	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Submit PO for Approval']"))).click();//send for approval
			 //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")))
			 	 
			 														//LOGOUT//
			 	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='fa fa-arrow-down']"))).click();
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Log Out']"))).click();
			 	
				                                                   //LOGIN// //BY PURCHASE HEAD//
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='username']"))).sendKeys("mehendales");
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='password']"))).sendKeys("test");      
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Log in']"))).click();
		      
		      
		      
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class = 'form-group table-responsive col-md-12 col-sm-12 col-xs-12']/table/tbody/tr[1]/td[1]/a"))).click();//PO pending for approval

		      
			 	Thread.sleep(2000);
			 	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@placeholder='Put your comment regarding PO']"))).click();
			 	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Approve PO']"))).click();
			 	Thread.sleep(2000);
			 	
			 	
		        
		        
		    }
		       
		               
		
		    
		public static void GrnCreate() throws InterruptedException {
			
			 driver.get("https://ops2uat.softcell.in/po/");
			 Thread.sleep(2000);
			 	
			
			String PoNumber=  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"example\"]/tbody/tr[1]/td[1]/a"))).getText();
	        System.out.println(PoNumber);
		
	        Thread.sleep(2000);
		 	
	        driver.get("https://ops2uat.softcell.in/grn/create-grn.html");

	        
	       
	       
	        //SELECTION//
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[2]/div/table/tbody/tr[1]/td[1]/label/div"))).click(); 
	        
	        //String PoNumber=  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[2]/div/table/tbody/tr[1]/td[1]/label/input"))).getText();
	        //System.out.println(PoNumber);
	        
	     
	     
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = \"grn[search][po_number]\"]"))).sendKeys(PoNumber);
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[1]/div[2]/div[6]/input"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[2]/div/table/tbody/tr[1]/td[1]/label"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Create GRN']"))).click();
	        Thread.sleep(1000);
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[10]/div[2]/div/div/div/div/div[4]/button[1]"))).click();
	        //GRN//
	        
	        

	        WebElement monthdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name = 'grn[is_previous_month]']")));
	        Select Month = new Select(monthdd);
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
	       Thread.sleep(1000);
	       new Actions(driver).moveToElement(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[12]/div[1]/div/table/tbody/tr[1]/td[6]")))).click().perform();
	       
	       //driver.findElement(By.xpath("/html/body/div[11]/div[1]/div/table/tbody/tr[2]/td[2]")).click();
	       
	       /*
	       WebElement supplierMonthdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[13]/div[1]/div/table/thead/tr[1]/th[2]/select[1]")));
	   	   Select SupplierMonth = new Select(supplierMonthdd);
	   	   String monthToBeSelected = "Jun";
	   	   SupplierMonth.selectByVisibleText(monthToBeSelected);
	   	
	   	    WebElement yeardd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[11]/div[1]/div/table/thead/tr[1]/th[2]/select[2]")));
	   	    Select year = new Select(yeardd);
	   	    String YearToBeSelected = "2025";
	   	    year.selectByVisibleText(YearToBeSelected);
	   	    //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[11]/div[1]/div/table/tbody/tr[1]/td[3]"))).click();
	   
	      
	       //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='invoice_scan_copy_1']"))).click();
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
		public static void InvoiceCreation() {
		
			driver.get("https://ops2uat.softcell.in/invoice/create-invoice.html");
			
			String STFNumber = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[3]/div[3]/div/div/div/form[2]/div/table/tbody/tr[1]/td[2]/a"))).getText();
		    System.out.println(STFNumber);	
		    
		    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name = 'stf[search][stf_number]']"))).sendKeys(STFNumber); //STF-SSTF Search field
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
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[13]/div[2]/div/div/div/div/div[4]/button[1]"))).click();  //proceed without applying taxes
	        
			
		}
		
		
	}


