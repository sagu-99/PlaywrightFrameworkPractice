package session10;

import com.microsoft.playwright.*;

public class TabHandling {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();

        Page page = browserContext.newPage();
        page.navigate("https://the-internet.herokuapp.com/windows");
        Page newTab = page.waitForPopup(() -> {
            page.getByText("Click Here").click();
        });
        newTab.waitForLoadState();
        System.out.println(newTab.title());
        String heading = newTab.locator("h3").textContent();
        System.out.println(heading);
        newTab.close();
    }
}
