package miniproject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraTest {

	public static void main(String[] args) throws InterruptedException {
		try {
		Scanner sc = new Scanner(System.in);
		
		FileInputStream fis = new FileInputStream("C:\\Users\\2467605\\eclipse-workspace\\TripPackageAutomation\\src\\test\\resources\\resources.properties");
		Properties pro = new Properties();
		pro.load(fis);
		
		WebDriver driver = null;
		int flag = -1;
		do {
			System.out.println("Choose a browser");
			System.out.println("-------------------------");
			System.out.println("1. Chrome\n2. Edge");
			System.out.println("-------------------------");
			System.out.print("Enter your choice: ");
			int t = sc.nextInt();
			if(t==1) {
				System.out.println("-------------------------");
				System.out.println("Opening the Chrome browser");
				driver = new ChromeDriver();
				flag = 1;
			}
			else if(t==2) {
				System.out.println("-------------------------");
				System.out.println("Opening the Edge browser");
				driver = new EdgeDriver();
				flag = 1;
			}
			else {
				System.out.println("-------------------------");
				System.out.println("Select Valid Option");
				System.out.println("-------------------------");
				System.out.println("-------------------------");
				flag = -1;
			}
		}
		while(flag==-1);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("http://www.yatra.com");
		driver.get(pro.getProperty("url"));
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[@class = 'style_cross__q1ZoV']/img")).click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,900)");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class = 'MuiBox-root css-1ug9qk6']/div")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		Set<String> handles = driver.getWindowHandles();
		List<String> last = new ArrayList<>(handles);
		
		driver.switchTo().window(last.get(1));
		wait.until(ExpectedConditions.titleIs("Domestic Flights Offers | Deals on Domestic Flight Booking | Yatra.com"));
		
		String actTitle = driver.getTitle();
		if(actTitle.equals("Domestic Flights Offers | Deals on Domestic Flight Booking | Yatra.com")) {
			System.out.println("-------------------------");
			System.out.println("Title of the page is Validated");
			System.out.println("-------------------------");
		}
		else {
			System.out.println("Title validation is failed");
			System.out.println("-------------------------");
		}
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='wfull bxs']")));
		String text = driver.findElement(By.xpath("//h2[@class='wfull bxs']")).getText();
		if(text.equals("Great Offers & Amazing Deals")) {
			System.out.println("Banner text is validated");
			System.out.println("-------------------------");
		}
		else {
			System.out.println("Banner text validation failed");
			System.out.println("-------------------------");
		}
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		
		File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
		
		sourcefile.renameTo(targetfile);
		System.out.println("Screenshot is saved!!");
		System.out.println("-------------------------");
		
		driver.findElement(By.linkText("Holidays")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@title='Amazing Thailand']")));
		WebElement hoverEle = driver.findElement(By.xpath("//li[@title='Amazing Thailand']"));
		Actions myAct = new Actions(driver);
		
		myAct.moveToElement(hoverEle).click().perform();
		
		handles = driver.getWindowHandles();
		last = new ArrayList<>(handles);
		
		driver.switchTo().window(last.get(2));
		
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@class='rnd-pck']//tr//td[1]")));
		List<WebElement> titleList = driver.findElements(By.xpath("//*[@class='rnd-pck']//tr//td[1]"));
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@class='rnd-pck']//tr//td[2]")));
		List<WebElement> priceList = driver.findElements(By.xpath("//*[@class='rnd-pck']//tr//td[2]"));

		FileWriter fw = new FileWriter("C:\\Users\\2467605\\eclipse-workspace\\TripPackageAutomation\\result.txt");
		
		System.out.println("List of Five Holiday Packages with its Price");
		System.out.println("-------------------------");
		fw.write("================================\n");
		for(int i=0;i<5;i++) {
			
			fw.write(titleList.get(i).getText()+"\n");
			fw.write(priceList.get(i).getText()+"\n");
			System.out.println("Title: "+titleList.get(i).getText());
			System.out.println("Price: "+priceList.get(i).getText());
			System.out.println("-------------------------");
			
		}
		fw.write("==================================\n");
		driver.quit();
		sc.close();
		fw.close();
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}