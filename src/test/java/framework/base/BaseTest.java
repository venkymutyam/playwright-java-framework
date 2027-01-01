package framework.base;

import com.microsoft.playwright.*;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.nio.file.Path;
import java.nio.file.Paths;

public abstract class BaseTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    protected Page page;

    @BeforeClass(alwaysRun = true)
    public void launchBrowser() {
        playwright = Playwright.create();
        boolean headless = Boolean.parseBoolean(Config.get("headless"));
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));
    }

    @BeforeMethod(alwaysRun = true)
    public void openPage() {
        context = browser.newContext(new Browser.NewContextOptions().setBaseURL(Config.get("baseUrl")));
        context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true));
        page = context.newPage();
    }

    @AfterMethod(alwaysRun = true)
    public void closePage(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String name = result.getName() + "-" + System.currentTimeMillis();
            Allure.addAttachment(name, new ByteArrayInputStream(page.screenshot()));
            Path trace = Paths.get("target", "traces", name + ".zip");
            context.tracing().stop(new Tracing.StopOptions().setPath(trace));
        } else {
            context.tracing().stop();
        }
        context.close();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        playwright.close();
    }
}
