package engrowGettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class LosLogin {

	public static void main(String[] args) {
		Browser browser = null;
		Page page = null;
		try {
			
		browser=Playwright.create().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(700));
		page=browser.newPage();
		page.navigate("https://engrow-uat.senseitech.com/engrow-uat-new/#/signin");
		PlaywrightAssertions.assertThat(page).hasTitle("Encore Originate");
		//String title=page.title(); -> this only to get the title, the above is to verify as well.
		//System.out.println(title);
		
		//Wrong user ID
		page.locator("xpath=//input[@type='text']").fill("admin123");
		page.locator("xpath=//input[@type='password']").fill("Engrow@1");
		//page.locator("//button[contains(text()='Sign In']");
		page.getByText("Sign In").click();
		PlaywrightAssertions.assertThat(page.locator(".cdk-overlay-container")).containsText("Bad credentials");
		
		//Wrong password
		page.locator("xpath=//input[@type='text']").fill("admin");
		page.locator("xpath=//input[@type='password']").fill("Engrow@123");
		page.getByText("Sign In").click();
		PlaywrightAssertions.assertThat(page.locator(".cdk-overlay-container")).containsText("Bad credentials");
		
		// blank user name
		page.locator("xpath=//input[@type='text']").fill("");
		page.locator("xpath=//div//mat-error[text()='This field is required']").isVisible();
		//PlaywrightAssertions.assertThat(page.locator(".mat-error-6").nth(0)).containsText("This field is required");
		page.locator("xpath=//input[@type='password']").fill("Engrow@1");
		page.getByText("Sign In").click();
		
		//Blank password
		page.locator("xpath=//input[@type='text']").fill("admin");
		page.locator("xpath=//input[@type='password']").fill("");
		page.locator("xpath=//div//mat-error[text()='This field is required']").isVisible();
		page.getByText("Sign In").click();
		
		//blank userName & password
		page.locator("xpath=//input[@type='text']").fill("");
		page.locator("xpath=//input[@type='password']").fill("");
		page.locator("xpath=//div//mat-error[text()='This field is required']").isVisible();
		page.getByText("Sign In").click();
		
		//valid credentials
		page.locator("xpath=//input[@type='text']").fill("admin");
		page.locator("xpath=//input[@type='password']").fill("Engrow@1");
		page.getByText("Sign In").click();
		
		//Verify login Successful message
		PlaywrightAssertions.assertThat(page.locator(".cdk-overlay-container")).containsText("successful");
		
		//Logout
		page.getByText("Welcome Administrator").click();
		page.getByText("Sign Out").click();
		
		//Verify LOGIN is visible
		PlaywrightAssertions.assertThat(page.getByText("LOGIN")).isVisible();
		
		}
		
		finally{
			page.close();
			browser.close();
		}
	
	}
}
