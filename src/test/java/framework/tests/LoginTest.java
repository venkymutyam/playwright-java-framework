package framework.tests;

import framework.base.BaseTest;
import framework.base.Config;
import framework.pages.LoginPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    public void validUserSeesProducts() {
        LoginPage login = new LoginPage(page).open();
        login.login(Config.get("username"), Config.get("password"));
        assertThat(login.title()).hasText("Products");
    }

    @DataProvider
    public Object[][] invalidLogins() {
        return new Object[][] {
            {"locked_out_user", Config.get("password"), "locked out"},
            {"standard_user", "wrong", "do not match"},
            {"", "", "Username is required"},
        };
    }

    @Test(dataProvider = "invalidLogins")
    public void invalidLoginShowsError(String user, String password, String message) {
        LoginPage login = new LoginPage(page).open();
        login.login(user, password);
        assertThat(login.error()).containsText(message);
    }
}
