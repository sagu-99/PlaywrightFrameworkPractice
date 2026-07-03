package session3;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class LaunchPersistentContextExample {

    public static <Page> void main(String[] args) {

        Playwright playwright = Playwright.create();
        Path userDataDir = Paths.get("user-profile-data");
        BrowserContext browserContext = playwright.chromium()
                .launchPersistentContext(userDataDir,new BrowserType.LaunchPersistentContextOptions()
                        .setHeadless(false)
                        .setSlowMo(500)
                       // .setChannel("chrome")
                        .setArgs(Arrays.asList("--start-maximized","disable-notifications"))
                        .setTimeout(30000));
        com.microsoft.playwright.Page page = browserContext.newPage();
        page.navigate("https://www.yatra.com");

    }
}
