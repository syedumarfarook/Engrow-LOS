package engrowGettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;



public class AddBankAc {

	public static void main(String[] args) {
		Browser browser = null;
		Page page = null;
		try {
			
		browser=Playwright.create().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
		page=browser.newPage();
		page.navigate("https://engrow-uat.senseitech.com/engrow-uat-new/#/signin");
		PlaywrightAssertions.assertThat(page).hasTitle("Encore Originate");
		//String title=page.title(); -> this only to get the title, the above is to verify as well.
		//System.out.println(title);
		
		//valid credentials
		page.locator("xpath=//input[@type='text']").fill("100066");
		page.locator("xpath=//input[@type='password']").fill("Engrow@1");
		page.getByText("Sign In").click();
		
		//verify login is successful
		PlaywrightAssertions.assertThat(page.locator(".cdk-overlay-container")).containsText("successful");
		
		page.locator(".mat-list-item-content").nth(2).click();
		page.getByPlaceholder("APPLICATION NUMBER").fill("10105");
		page.locator("//i[text()='search']").click();
		//page.locator("i:has-text('Search')").click();
		page.locator("td:has-text('10105')").click();
		page.locator("mat-icon:has-text('launch')").click();
		//page.locator("mat-panel-title:has-text('APPLICANT')").nth(0).click();
		//using xPath
		page.pause();
		page.locator("#mat-expansion-panel-header-10").click();
		page.waitForSelector("mat-nav-list");
		page.locator("#cdk-accordion-child-10").getByText("BANK ACCOUNTS").click();
		page.locator("i:has-text('add')").click();
		page.locator("//mat-select[@formcontrolname= 'accountType']").click();
		//page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Current")).click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Current")).click();
		page.locator("//input[@formcontrolname=\"accountNumber\"]").fill("87654321");
		page.locator("//input[@formcontrolname=\"accountHolderName\"]").fill("Syed Umar Farook");
		page.locator("//input[@formcontrolname=\"bankName\"]").fill("Bank Of India");
		page.locator("//input[@formcontrolname=\"branchName\"]").fill("Jayanagara");
		page.locator("//input[@formcontrolname=\"ifsc\"]").fill("ABCD7654321");
		page.locator("//input[@formcontrolname=\"micr\"]").fill("987654321");
		page.locator("//input[@formcontrolname=\"branchName\"]").fill("Jayanagara");
		page.locator("//input[@formcontrolname=\"bankingSince\"]").fill("05");
		page.locator("xpath=//mat-icon[text()='done']").nth(0).click();
		
		}
		finally {
			page.close();
			browser.close();

	}

}
}
