package swaglabs1;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	import java.util.List;
	public class swaglabslogin {
		public static WebDriver driver;

	    public static void main(String[] args) throws InterruptedException {
	       

	         driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com/");

	        // ---- LOGIN ----
	        driver.findElement(By.id("user-name")).sendKeys("standard_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();

	        Thread.sleep(3000);

	        // ---- FIND ALL PRODUCTS AND PRICES ----
	        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
	        List<WebElement> addToCartButtons = driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"));

	        for (int i = 0; i < prices.size(); i++) {
	            String priceText = prices.get(i).getText().replace("$", "");
	            double priceValue = Double.parseDouble(priceText);

	            if (priceValue < 10.0) {
	                // Add to cart
	                addToCartButtons.get(i).click();
	                System.out.println("Added item with price: $" + priceValue);
	            }
	        }

	        // ---- VERIFY CART ----
	        driver.findElement(By.className("shopping_cart_link")).click();

	        Thread.sleep(2000);
	        System.out.println("Items added to cart successfully!");

	        // ---- CLEANUP ----
	       // driver.quit();
	    }
	}




