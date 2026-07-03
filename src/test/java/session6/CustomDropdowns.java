package session6;

import com.microsoft.playwright.*;

public class CustomDropdowns {

    public static void main(String[] args) {

        //1. Click on the dropdown to open the options
        //2. Click on the desired option 

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
    }
}
