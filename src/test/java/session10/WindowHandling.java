package session10;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WindowHandling {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();

        Page page = browserContext.newPage();
        page.navigate("https://demo.automationtesting.in/Windows.html");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Open New Seperate Windows")).click();

        Page newWindow = page.waitForPopup(() -> {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("click")).click();
        });
        System.out.println(newWindow.title());
        Locator logo = newWindow.locator(".navbar-brand");

        // Get the tooltip text from the title attribute
        String tooltip = logo.getAttribute("title");
        System.out.println(tooltip);
        newWindow.close();

    }
}
