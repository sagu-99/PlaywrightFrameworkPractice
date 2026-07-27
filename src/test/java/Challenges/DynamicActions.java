package Challenges;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.*;

public class DynamicActions {

    public static Page page;
    static String CARD = "Dynamic Actions";

    public static void main(String[] args) {
        getPage().navigate("https://sdetlabs.netlify.app/");
        clickLaunchChallenge(CARD);
        asyncActionWithSpinner(page);
        delayedClickAndStateCheck(page);
        dynamicTextContent(page);
        dynamicDOMElementCreation(page);
    }

    private static Page getPage() {
        if (page != null) {
            return page;
        } else {
            page = initializePlaywright();
        }
        return page;
    }

    private static Page initializePlaywright() {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().
                launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        return browserContext.newPage();
    }

    private static void teardown(Page page) {
        page.close();
    }

    public static void clickLaunchChallenge(String cardName) {
        Locator cards = getPage().locator(".card");
        Locator card = cards.filter(new Locator.FilterOptions().setHasText(cardName));
        Locator launchChallenge = card.getByRole(AriaRole.LINK);
        launchChallenge.click();
    }

    private static void asyncActionWithSpinner(Page page){
        page.waitForLoadState(LoadState.NETWORKIDLE);
        Locator startLoadingButton = page.locator("#trigger-async");
       // startLoadingButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        startLoadingButton.click();
        Locator spinner = page.locator("#async-spinner");
        spinner.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        String outputText = page.locator("//div[@id='async-output']/strong").innerHTML();
        assert page.locator("#async-output").isVisible();
        //assertEquals(outputText.contains("Process Complete!"), "Process Complete!");
    }

    private static void delayedClickAndStateCheck(Page page) {
        Locator enableTimerLocator = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Start 3s Enable Timer"));
        enableTimerLocator.click();
        Locator clickMeLocator = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Click Me (Active!)"));
        clickMeLocator.waitFor(new Locator.WaitForOptions().setState((WaitForSelectorState.VISIBLE)));
        clickMeLocator.click();
        assert page.locator("#delayed-output").isVisible();
        String expectedText = page.locator("#delayed-output").textContent();
        assertEquals("Success! Delayed button click registered successfully.", expectedText);
    }

    private static void dynamicTextContent(Page page){

        Locator staticText = page.getByText("Status Indicator: ");
        Locator initialStateLocator = page.locator("#dynamic-status");
        String initialState = initialStateLocator.textContent();

        // 2. FORCE Playwright to wait until "State A" is actively visible on screen
// This prevents Java from executing ahead of the browser's initial rendering
        assertThat(initialStateLocator).hasText(
                Pattern.compile("State A"),
                new LocatorAssertions.HasTextOptions().setTimeout(5000)
        );

// 3. NOW wait for the automatic background process to change it away from "State A"
        assertThat(initialStateLocator).not().hasText("State A",
                new LocatorAssertions.HasTextOptions().setTimeout(10000));

// 4. Capture the final state (e.g., State D) the exact millisecond it changes
        String newState = initialStateLocator.textContent().trim();
        System.out.println("Step 2 Success: Status automatically changed to: " + newState);

// 5. Final validation
        assertNotEquals("State A", newState, "Status remained stuck on State A!");
    }

    private static void dynamicDOMElementCreation(Page page){

        Locator injectElement = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Inject Element"));
        injectElement.click();
        Locator text = page.getByText("Injected Element #1");
        text.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        assert page.getByText("Injected Element #1").isVisible();
        System.out.println("All the validations completed Successfully");
    }
}
