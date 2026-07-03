package session6;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

public class AjaxLoad {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://testautomationpractice.blogspot.com/p/gui-elements-ajax-hidden.html");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Load AJAX Content")).click();
        Locator ajaxContent = page.locator("#ajaxContent p");
       // page.waitForLoadState(LoadState.NETWORKIDLE);
       // ajaxContent.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(5000);
        String content = ajaxContent.innerText(new Locator.InnerTextOptions().setTimeout(5000));
        System.out.println(content);

    }
}
