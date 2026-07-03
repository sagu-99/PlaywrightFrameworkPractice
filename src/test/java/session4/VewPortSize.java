package session4;

import com.microsoft.playwright.*;

import java.util.Arrays;

public class VewPortSize {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList("--start-maximized")));
       // BrowserContext browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(1280,720));
        BrowserContext browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        com.microsoft.playwright.Page page = browserContext.newPage();

        browserContext.setDefaultTimeout(10000);

    }
}
