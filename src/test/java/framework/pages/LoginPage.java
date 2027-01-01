package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public LoginPage open() {
        page.navigate("/");
        return this;
    }

    public void login(String username, String password) {
        page.locator("#user-name").fill(username);
        page.locator("#password").fill(password);
        page.locator("#login-button").click();
    }

    public Locator title() {
        return page.locator(".title");
    }

    public Locator error() {
        return page.locator("[data-test='error']");
    }
}
