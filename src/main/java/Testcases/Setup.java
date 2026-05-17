package Testcases;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;

public class Setup {
	
	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		
		Browser  browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		Page page = browser.newPage();
		
		page.navigate("https://www.google.com/");
		System.out.println("Google is opened");

		// type "hello world" into the Google search box and submit
		page.fill("#APjFqb", "hello world");
		// press Enter to submit the search
		page.press("#APjFqb", "Enter");
		// print results page title
		System.out.println("Results page title: " + page.title());

		// close browser and Playwright
		browser.close();
		playwright.close();
		
	
	}
	
	

}
