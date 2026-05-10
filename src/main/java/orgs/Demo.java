package orgs;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class Demo {

	public static void main(String[] args) {
//		Playwright playwright 
//		Webdriver driver = new chromeDriver();
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
		BrowserContext context = browser.newContext();
		BrowserContext context1 = browser.newContext();
		Page page = context.newPage();
//		Page page1 = context1.newPage();
		page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
//		page1.navigate("https://www.amazon.co.in");
//		page.getByRole(AriaRole.LINK,new GetByRoleOptions().setName("Log in")).click();
//		page.locator("a[class='nav-link']").nth(5).click();//6-1=5
//		page.locator("input[name='radioButton']").nth(1).click();
//		page.locator("select#dropdown-class-example").selectOption("Option3");
		page.locator("input#checkBoxOption2").check();
		page.pause();
		
	}
}
