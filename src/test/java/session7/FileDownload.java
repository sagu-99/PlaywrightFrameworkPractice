package session7;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

public class FileDownload {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://testautomationpractice.blogspot.com/");
        Locator downloadLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Download Files"));
        downloadLink.click();
        Locator testArea = page.getByLabel("Enter Text:");
        //testArea.type("Test_File", new Locator.TypeOptions().setDelay(200));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Generate and Download Text File")).click();
        Download download = page.waitForDownload(() ->  {
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Download Text File")).click();
        });
        String fileName = download.suggestedFilename();
        download.saveAs(Paths.get("/Users/sagar/Documents/"+fileName));
    }
}
