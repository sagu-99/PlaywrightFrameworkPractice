package session9;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class BrowserEvents {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create(); //one Time
        Browser browser =  playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://the-internet.herokuapp.com/javascript_alerts");
        page.onDialog(dialog -> {
            System.out.println(dialog.message());
            dialog.accept();
        });
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Click for JS Alert")).click();

    }

}
