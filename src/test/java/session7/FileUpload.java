package session7;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUpload {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://qa-automation-practice.netlify.app/file-upload.html");
        //write code to upload a file
        Path path = Paths.get("C:/Users/DELL/Desktop/download.png");
        Locator chooseFile = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose file"));
        chooseFile.setInputFiles(path);

    }
}
