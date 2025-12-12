package engrowGettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class EngrowLogin {

	public static void main(String[] args) {
	    Playwright pw=Playwright.create();
		//BrowserType browsertype=pw.chromium();
	    BrowserType browsertype=pw.chromium();
		Browser browser=browsertype.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("msedge"));
		Page page= browser.newPage();
		page.navigate("https://engrow-uat.senseitech.com/engrow-test-new/#/signin");
		String title=page.title();
		System.out.println("Title is "+ title );
		page.close();
		browser.close();
		pw.close();
		

	}

}
