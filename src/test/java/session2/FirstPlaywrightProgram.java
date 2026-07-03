package session2;

import com.microsoft.playwright.*;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FirstPlaywrightProgram {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://www.orangehrm.com");
        assertThat(page).hasTitle(Pattern.compile("OrangeHRM"));
        System.out.println(page.title());

        BrowserContext context1 = browser.newContext();
        Page page1 = context.newPage();
        page1.navigate("https://www.toolsqa.com");
        System.out.println(page1.title());
        browser.close();
        playwright.close();

    }
}
