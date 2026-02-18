

	package PAGEPACKAGE;

	import java.io.FileInputStream;
import java.io.IOException;
	import java.net.HttpURLConnection;
	import java.net.URI;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.openqa.selenium.support.ui.Select;
	import org.testng.Assert;
	



	public class Pageclass {
		ChromeDriver driver;
		@FindBy(xpath = "//*[@id=\"NavStandard\"]/div[5]/search-popdown/details/summary")
		WebElement search;
		
		
		@FindBy(xpath = "//*[@id=\"searchInput-desktop\"]")
		WebElement inputtext;
		
		@FindBy(xpath="//*[@id=\"selectYear\"]")
		WebElement year;
		
		@FindBy(xpath = "//*[@id=\"NavStandard\"]/div[5]/div[1]/a")
		WebElement login;
		
		
		
	
		
		


		
		 public Pageclass(ChromeDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
		
		
		//-----------SEARCH ICON-----------------------------------------------
		 public void action() throws InterruptedException {
			    Actions act = new Actions(driver);

			    search.click();
			    inputtext.sendKeys("vase");
			    act.sendKeys(Keys.ENTER).perform(); 

			    Thread.sleep(1000);
			    System.out.println("item searched");
			}
//-------------------MOUSE HOVERING--------------------------------------------
		 public void mouseOvering() throws InterruptedException {
			 WebElement kitchen=driver.findElement(By.xpath("//*[@id=\"NavStandard\"]/div[3]/div[2]/a"));
			 WebElement oil=driver.findElement(By.xpath("//*[@id=\"dropdown-1d709858ae981b6e6adb7dc02bc38a28\"]/div/div/div[1]/div[2]/a[2]/span"));
			 Actions act=new Actions(driver);
			 act.moveToElement(kitchen).perform();
			 Thread.sleep(1000);
			 oil.click();
			 System.out.println("mouseovering is performing");
			 
			 
			 
			 
					 
			 
		 }
//--------------------DATA DRIVEN-------------------------------------------
		 public void dataDrivenpg() throws IOException, InterruptedException {

		        FileInputStream file = new FileInputStream("\"C:\\Users\\USER\\Downloads\\data.csv\"");

		        XSSFWorkbook Wb = new XSSFWorkbook(file);
		        XSSFSheet sh = Wb.getSheet("Sheet1"); 

		        int rowcount = sh.getLastRowNum();
		        System.out.println(rowcount);

		        for (int i = 1; i <= rowcount; i++) {

		            String username = sh.getRow(i).getCell(0).getStringCellValue(); // username
		            String password = sh.getRow(i).getCell(1).getStringCellValue(); // password
		            
		            login.click();
		            driver.findElement(By.id("CustomerEmail")).clear();
		            driver.findElement(By.id("CustomerEmail")).sendKeys(username);

		            driver.findElement(By.id("CustomerPassword")).clear();
		            driver.findElement(By.id("CustomerPassword")).sendKeys(password);

		            driver.findElement(By.xpath("//*[@id=\"CustomerLogin\"]/button")).click();
		            Thread.sleep(2000);
		            System.out.println("data driven succesful");
		          
		           
		        }

		      
		    }

//		---------------DROP DOWN------------------------------------------------
		public void field() {
			
			Select sc=new Select(year);
			sc.selectByVisibleText("2020");
			driver.navigate().back();
			String selectedValue = sc.getFirstSelectedOption().getText();

			// verify and print
			if (selectedValue.equals("2020")) {
			    System.out.println("2020 is selected");
			} else {
			    System.out.println("2020 is not selected");
			}

			
		}
		//--------------URL VERIFICATION-----------------------------------------
		public void Urlverification() {
			String expectedURL=driver.getCurrentUrl();
			String actual="https://market99.com/";
			Assert.assertEquals(expectedURL, actual);
			System.out.println("url verified");
			
			
		}
		//---------------RESPONSECODE--------------------------------------------
		public void responseCode() throws Throwable, IOException {
			
	String baseURL="https://market99.com/";

	        URI ob = new URI(baseURL);
	        HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();

	        int responseCode = con.getResponseCode();
	        System.out.println("Response Code: " + responseCode);

	        if (responseCode == 200) {
	            System.out.println("Successful link");
	        } 
	        else if (responseCode == 404) {
	            System.out.println("Broken link");
	        } 
	        else {
	            System.out.println("Other link status: " + responseCode);
	        }
		}
		//---------------TITLE VERIFICATION--------------------------------------
		
		public void titleverification() {
			 String expectttile="Maket 99";
			String title=driver.getTitle();
			if(expectttile.equals(title)) {
				System.out.println("title verified pass");
			}else {
				System.out.println("title verified failed");
			}
		}
		//-----------------LOGO VERIFICATION---------------------------------------
		public void logoVerification() {
			WebElement logo=driver.findElement(By.xpath("//*[@id=\"SiteHeader\"]/div[2]/h1/a[2]"));
			if(logo.isDisplayed())	{
			System.out.println("logo is present");
			}else {
				System.out.println("logo is not present");
			}
		}
	
		public void end() {
			driver.quit();
		}

	}

