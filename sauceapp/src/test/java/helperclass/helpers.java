package helperclass;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class helpers {

	static WebDriver dri;
	public helpers(WebDriver dri) {
        this.dri = dri;
        PageFactory.initElements(dri, this);
    }
	 public String getErrorText() {
		 String errorText = dri.findElement(By.xpath("//h3[@data-test='error']")).getText();
          return errorText;

}
	 
	 public int getProductCount() {
	        List<WebElement> count = dri.findElements(By.xpath("//div[@class='inventory_list']//div[@class='inventory_item']"));

		 return count.size();
		 
		 
	 }
	 public Select Sorting_AtoZ() {
		    WebDriverWait wait = new WebDriverWait(dri, Duration.ofSeconds(10));

		    // Wait for the dropdown to be visible and clickable
		    WebElement dropdown = wait.until(
		        ExpectedConditions.elementToBeClickable(By.xpath("//select[@class='product_sort_container']"))
		    );

		    Select items = new Select(dropdown);

		    // Print number of options for debugging
		    System.out.println("Dropdown options count: " + items.getOptions().size());
		    for (WebElement option : items.getOptions()) {
		        System.out.println("Option: " + option.getText());
		    }

		    return items;
		}
	 
	 public List<String> productName() {
		    WebDriverWait wait = new WebDriverWait(dri, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[contains(@class,'inventory_item_name')]")));

		    List<WebElement> products = dri.findElements(By.xpath("//div[contains(@class,'inventory_item_name')]"));
		    List<String> productNames = new ArrayList<>();

		    for (WebElement product : products) {
		        productNames.add(product.getText());
		    }

		    System.out.println("Products found: " + productNames.size());
		    for (String productName : productNames) {
		        System.out.println(productName);
		    }
		    return productNames;
		}
	  
	 public WebElement AddCart() {
		 
		    return dri.findElement(By.xpath("//button[text()='Add to cart']"));
		}
	 public void RemoveCart() {
		    WebDriverWait wait = new WebDriverWait(dri, Duration.ofSeconds(10));
		    WebElement removeBtn = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(@class,'btn_secondary')]")
		    ));
		    removeBtn.click();
		    System.out.println(" Item removed from cart successfully");
		}
	  
	 
	  public String getTitle() {
		// TODO Auto-generated method stub

		  String title=dri.getTitle();
		  return title;

	  }

	  	  }
	 