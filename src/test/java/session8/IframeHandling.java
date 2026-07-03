package session8;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class IframeHandling {

    public static void main(String[] args) {

        //How Selenium handles iFrame
        //1. identify iFrame using any locator
        //2. Switch to the iFrame using switchTo method in selenium
        //3. Identify the element you want some action on
        //4. Perform action on element
        //5. Switch Context back to default content

        //How Playwright handles iFrame
        //1. identify iFrame using any locator
        //2. Identify the element you want some action on
        //3. Perform action on element
//    page.frameLocator("#payment-frame")
//            .locator("#cardNumber")
//    .fill("4111111111111111");


        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://demo.automationtesting.in/Frames.html");
        FrameLocator frameLocator = page.frameLocator("#singleframe");
        Locator locator = frameLocator.getByRole(AriaRole.TEXTBOX);
        locator.fill("This is the textbox inside frame");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Iframe with in an Iframe")).click();
        System.out.println("Clicked on Iframe inside Iframe link");
    }
}
