package pages;

import com.microsoft.playwright.Page;

public class HomePage {

	private final	Page page;
	private final   String AdminLink = "li:nth-child(1) > a > span";
	
	public HomePage(Page page) {
		this.page = page;
			}

	public void clickAdminlink() {
		page.locator(AdminLink).click();
		}
	}
