package session8;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class FrameInsideFrame {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://demo.automationtesting.in/Frames.html");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Iframe with in an Iframe")).click();
        Frame frame = page.frameByUrl("https://demo.automationtesting.in/MultipleFrames.html");
        FrameLocator frameLocator = frame.frameLocator("//iframe[@src='SingleFrame.html']");
        Locator locator = frameLocator.getByRole(AriaRole.TEXTBOX);
        locator.fill("This is the textbox inside frame");
        System.out.println("Entered text in textbox frame inside frame");

    }
}
