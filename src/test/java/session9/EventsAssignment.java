package session9;

import com.microsoft.playwright.*;

public class EventsAssignment {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://demoqa.com/alerts");
        page.onDialog(dialog -> {
            System.out.println("Prompt text: " + dialog.message());
            dialog.accept("I am prompt alert");
    });

        page.locator("#promtButton").click();




    }
}
