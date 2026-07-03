package session6;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class LocatorsExample {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://demoqa.com/text-box");
        Locator fullName = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Full Name").setExact(true));
        fullName.fill("XYZ");
        Locator email = page.getByPlaceholder("name@example.com");
       // email.fill("abc@gmail.com");
        email.pressSequentially("abc@gmail.com", new Locator.PressSequentiallyOptions().setDelay(200));
        email.press("ControlOrMeta+A"); // This will be cross-platform modifier Windows/macOS
        Locator curAddress = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Current Address"));
        curAddress.fill("Current Address");
        Locator permAddress = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("").setExact(true));
        permAddress.fill("Permanent Address");
        Locator submitButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit").setExact(false));
        submitButton.click();
    }
}
