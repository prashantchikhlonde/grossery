package pattern.grossery;


import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class App {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
    	WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait w =new WebDriverWait(driver, Duration.ofSeconds(10));
		String[] itemsNeeded= {"Cucumber","Brocolli","Beetroot"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		addItems(driver,itemsNeeded);
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button.promoBtn")).click();
		//explicit wait
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		Thread.sleep(4000);

		add(driver);

		Thread.sleep(6000);
		
		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
		driver.findElement(By.cssSelector("select[style='width: 200px;']")).sendKeys("Ind");
		driver.findElement(By.xpath("//option[@value=\"India\"]")).click();
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();

		}

		public static void addItems(WebDriver driver,String[] itemsNeeded)
		{
		int j=0;
		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		for(int i=0;i<products.size();i++)
		{
		//Brocolli - 1 Kg
		//Brocolli,    1 kg
		String[] name=products.get(i).getText().split("-");
		String formattedName=name[0].trim();
		//format it to get actual vegetable name
		//convert array into array list for easy search
		//  check whether name you extracted is present in arrayList or not-
		List itemsNeededList = Arrays.asList(itemsNeeded);
		if(itemsNeededList.contains(formattedName))
		{
		j++;
		//click on Add to cart
		driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
		if(j==itemsNeeded.length)
		{
		break;
		}}}}
		
		
		public static void add(WebDriver driver) {

	        String totAmtStr = driver.findElement(By.cssSelector("span.totAmt")).getText();   // Before discount total
	        String disStr = driver.findElement(By.cssSelector("span.discountPerc")).getText(); // e.g. "10%"
	        String discountAmtStr = driver.findElement(By.cssSelector("span.discountAmt")).getText(); // Discount amount

	        double total = Double.parseDouble(totAmtStr);
	        double discountPercent = Double.parseDouble(disStr.replace("%", "")); 
	        double discountAmountFromUI = Double.parseDouble(discountAmtStr);

	        double calculatedDiscount = (total * discountPercent) / 100;
	        double finalAmount = total - calculatedDiscount;
	        
	        double uiFinal = Double.parseDouble(driver.findElement(By.cssSelector("span.discountAmt")).getText());

	        if(uiFinal == finalAmount) {
	            System.out.println("Final billing is correct");
	        } else {
	            System.out.println("Final billing incorrect");
	        }

			

    
		  }}
