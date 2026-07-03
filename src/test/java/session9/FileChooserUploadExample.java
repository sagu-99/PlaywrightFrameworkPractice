package session9;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FileChooserUploadExample {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create(); //one Time
        Browser browser =  playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://the-internet.herokuapp.com/javascript_alerts");
        Path filePath = Paths.get("C:/Users/DELL/Desktop/download.png");
        FileChooser filechooser = page.waitForFileChooser(() -> {
            page.locator("#file-upload").click();
        });
        page.setInputFiles("#file-upload",filePath);
        page.click("#file-submit");

        // Verify Upload
        System.out.println("Uploaded with setInputFiles: "+page.locator("h3").textContent());

    }
}
