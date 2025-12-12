package engrowGettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class EngrowAppSearch {

	public static void main(String[] args) {
		Browser browser = null;
		Page page = null;
		try {
			
		browser=Playwright.create().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(400));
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
		page.getByPlaceholder("APPLICATION NUMBER").fill("10118");
		page.locator("//i[text()='search']").click();
		//page.locator("i:has-text('Search')").click();
		page.locator("td:has-text('10118')").click();
		page.locator("mat-icon:has-text('launch')").click();
		//page.locator("mat-panel-title:has-text('APPLICANT')").nth(0).click();
		//using xPath
		page.locator("xpath=//mat-panel-title[text()='APPLICANT']").nth(0).click();
		
		
		page.waitForSelector("mat-nav-list");
		page.locator("//mat-list-item//div[contains(text(),'KYC PROOFS')]").nth(1).click();
		
		
		//page.getByText("Passport").click();
		//page.locator("//div[text()='Passport']/ancestor::mat-radio-button").click();
		page.locator("#mat-radio-12 > .mat-radio-label > .mat-radio-container > .mat-radio-outer-circle").click();
		//page.pause();
		page.locator("xpath=//button//mat-icon[contains(text(),'delete')]").click();
		page.locator("xpath=//div//button[contains(text(),'Delete')]").click();
		//page.getByRole("button, { name: 'Delete' }");
		
		//page.locator("xpath=//div[contains(@class,'mat-list-item-content') and contains(.,'KYC PROOFS')]").click();
		page.locator("i:has-text('add')").click();
		page.locator("xpath=//mat-select[@formcontrolname='documentProof']").click();
		page.waitForSelector("mat-select");

		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("PAN")).click();
		
		page.locator("xpath=//mat-select[@formcontrolname='documentProof']").click();
		page.waitForSelector("mat-select");
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Passport")).click();
		
		page.waitForSelector(".mat-form-field-infix");
		page.locator("xpath=//input[@formcontrolname='documentNumber']").fill("K1234567");
		
		page.locator("xpath=//mat-icon[text()='done']").click();
		page.pause();
		
		
		
		
		
		
		
		
		
		
		//Add address
		
		page.locator("//mat-list-item//div[contains(text(),'ADDRESSES')]").nth(1).click();
		
		page.locator("i:has-text('add')").click();
		
		//PREMISE ADDRESS
		page.locator("xpath=//mat-select[@formcontrolname='addressType']").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Present")).click();
		page.locator("xpath=//input[@formcontrolname='firstLine']").fill("Silk Board");
		page.locator("xpath=//input[@formcontrolname='secondLine']").fill("Bengaluru");
		page.locator("xpath=//input[@formcontrolname='thirdLine']").fill("Karnataka");
		page.locator("xpath=//input[@formcontrolname='pinCode']").fill("560049");
		page.locator("xpath=//input[@formcontrolname='landmark']").fill("Near BTM metro station");
		
		page.locator("//mat-select[@formcontrolname=\"country\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("India")).click();
		
		
		page.locator("//mat-select[@formcontrolname=\"state\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Tamil Nadu")).click();
		
		page.locator("//mat-select[@formcontrolname=\"district\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Salem")).click();
		
		
		page.locator("//mat-select[@formcontrolname=\"city\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Chennai")).click();
		
		//PREMISE CONTACT
		page.locator("//input[@formcontrolname=\"mobileNumber\"]").fill("9848421771");
		page.locator("//input[@formcontrolname=\"alternateNumber\"]").fill("7013023683");
		page.locator("//input[@formcontrolname=\"landlineNumber\"]").fill("8987766991");
		page.locator("//input[@formcontrolname=\"email\"]").fill("umar.farooq@sen-sei.in");
		
		//PREMISE PROFILE
		page.locator("//input[@formcontrolname=\"durationOfStay\"]").fill("10");
		
		page.locator("//mat-select[@formcontrolname=\"propertyOwnership\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Owned")).click();
		
		page.locator("//mat-select[@formcontrolname=\"locality\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Poor")).click();
		
		page.locator("//mat-select[@formcontrolname=\"roofType\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Cement Sheet")).click();
		
		page.locator("//mat-select[@formcontrolname=\"flooring\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText("Marble")).click();
		
		page.locator("//mat-select[@formcontrolname=\"standardOfLiving\"]").click();
		page.locator("mat-option").filter(new Locator.FilterOptions().setHasText(" Good")).click();
		
		page.locator("xpath=//mat-icon[text()='done']").click();
}
		
		finally{
			page.close();
			browser.close();
		}
	}
}
