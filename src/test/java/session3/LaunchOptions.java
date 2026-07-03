package session3;

import com.microsoft.playwright.*;

import java.net.Proxy;
import java.util.Arrays;

public class LaunchOptions {

    public static void main(String[] args) {

        /*
        * 1. headless: true/false
        * 2. slowMo: number (ms)
        * 3. channel: "chrome","chromium","msedge","firefox","chromium-edge"
        * 4. args: array of string(command line arguments to pass to the browser instance
        * 5. executablePath: string (path to the browser executable)
        * 6. env: object (environment variables to pass to the browser process
        * 7. timeout: number (ms) - maximum time to wait for the browser instance to start
        * 8. proxy: object (proxy settings for the browser instance
        * 9. downloadsPath: string (path to save download files)
        * 10. firefoxUserPrefs: object (Firefox user preferences)
         */

        Playwright playwright = Playwright.create();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions();
                options.setHeadless(false);
                options.setSlowMo(500);
            //    options.setChannel("chrome");
                options.setArgs(Arrays.asList("--start maximized", "--disable-notifications"));
               // options.setExecutablePath("/path/to/chrome");
                options.setEnv(System.getenv());
                options.setTimeout(3000);
               // options.setProxy(new ProxySettings("http://proxyserver:8080"));

        Browser browser = playwright.chromium().launch(options);
        BrowserContext browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        Page page = browserContext.newPage();
        page.navigate("https://www.yatra.com");
    }
}
