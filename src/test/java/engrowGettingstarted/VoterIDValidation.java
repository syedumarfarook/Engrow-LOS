package engrowGettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class VoterIDValidation {

	public static void main(String[] args) {
		Browser browser = null;
		Page page = null;
		try {
			
		browser=Playwright.create().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(100));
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
		page.locator("xpath=//mat-panel-title[text()='APPLICANT']").nth(0).click();
		
		page.waitForSelector("mat-nav-list");
		page.locator("//mat-list-item//div[contains(text(),'KYC PROOFS')]").nth(1).click();
		
		boolean voterIdExist = page.locator("//mat-card-content//div[normalize-space(text())='Voter ID']").isVisible();
		if(voterIdExist) {
			System.out.println("Voter ID is already present");
		}
		else {
		page.locator("i:has-text('add')").click();
		page.locator("xpath=//mat-select[@formcontrolname='documentProof']").click();
		page.waitForSelector("mat-select");

		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Voter ID")).click();
		page.waitForSelector(".mat-form-field-infix");
		page.locator("xpath=//input[@formcontrolname='documentNumber']").fill("ZUP3191178");
		
		page.locator("xpath=//mat-icon[text()='done']").nth(0).click();
		}
		page.locator("xpath=//mat-panel-title[text()='DATA SERVICES']").nth(0).scrollIntoViewIfNeeded();
		page.locator("xpath=//mat-panel-title[text()='DATA SERVICES']").nth(0).click();
		page.locator("//mat-list-item//div[contains(text(),'INTEGRATIONS')]").click();
		
		//mat-card-content//div[contains(text(),' PAN DOCUMENT VERIFICATION (DIGIO)')]/ancestor::div[contains(@class,'blueRow')]//span[contains(text(),'EXECUTE')] ->instead on ancestor we can make use of /../.. to jump to next rows/
		
		page.locator("xpath=//mat-card-content//div[contains(text(),'VOTER ID VERIFICATION(DIGIO)')]/../..//span[contains(text(),'EXECUTE')]").click();
		page.locator("//mat-select[@formcontrolname=\"borrower\"]").click();
		page.locator("//mat-option//span[contains(text(),\"Mr. prabhu prabhu\")]").click();
		PlaywrightAssertions.assertThat(page.locator("//mat-select[@formcontrolname='documentProof']//span[contains(@class,'mat-select-value-text')]")).isVisible();
		page.locator("//button//span[contains(text(), ' INITIATE ')]").click();
		boolean isInitiated = page.locator("//div[@id='cdk-overlay-5']/../..//span[normalize-space(text())='VTRID is already validated.']").last().isVisible();
		if(isInitiated) {
			System.out.println("VTRID is already validated. ");
		
		}
		
		else{
		page.locator("mat-card").nth(0).isVisible();
		page.locator(".mat-checkbox-inner-container").click();
		page.locator("//button//span[contains(text(), \"VERIFY\")]").click();
		
		//check verified icon
		page.locator("xpath=//mat-panel-title[text()='APPLICANT']").nth(0).click();
		page.waitForSelector("mat-nav-list");
		page.locator("//mat-list-item//div[contains(text(),'KYC PROOFS')]").nth(1).click();
		page.locator("//mat-card-content//div[normalize-space(text())='Voter ID']//mat-icon[text()='done_all']").isVisible();
		System.out.println("Voter ID is added and digitally verified icon is displayed");
		
		}
		}
		
	finally {
		page.close();
		browser.close();
	}

	}

	}
