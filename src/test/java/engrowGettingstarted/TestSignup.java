package engrowGettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class TestSignup {

	public static void main(String[] args) {
		Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page=browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/signup");
		page.getByText("New user? Signup");
		page.locator(".submit-btn");
		PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isDisabled();
		page.getByPlaceholder("Name").fill("Umar");
		page.getByPlaceholder("Email").fill("Umar123@gmail.com");
		page.getByPlaceholder("Password").fill("Umar@1234");
		page.getByText("Playwright").click();
		page.locator("xpath=//input[@value='Female']").click();
		PlaywrightAssertions.assertThat(page.locator("xpath=//input[@value='Female']")).isChecked();
		page.locator("#state").selectOption("Andhra Pradesh");
		String hobbies[]= {"Dancing","Swimming"};
		page.locator("#hobbies").selectOption(hobbies);
		PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isEnabled();
		page.locator(".submit-btn").click();
		
		
		

	}

}
