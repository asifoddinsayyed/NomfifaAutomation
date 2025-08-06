import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ADailryPractice {

	public static void main(String[] args) {
		
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		
//		driver.get("https://www.amazon.in/");
//		driver.quit();
		
		String [] arr = {"java","C","C++","java","Python"};
		boolean flag = false;
		
		for ( int i=0; i<arr.length; i++)
		{ 
			for ( int j=i+1; j<arr.length; j++)
				if (arr[i] == arr[j])
				{
					System.out.println("Duplicate Element  :" + arr [i]);
					flag=true;
				}
		}
		
		if (flag==false)
		{
			System.out.println("Element is not duplicate");
		}
		
		
		
				
		}

}
