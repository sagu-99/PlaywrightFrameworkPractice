package Challenges;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.MouseButton;
import static org.testng.Assert.assertEquals;

public class MouseActions {

    public static Page page;
    static String ALERTS_CARDS = "Mouse Actions";

    public static void main(String[] args) {
        getPage().navigate("https://sdetlabs.netlify.app/");
        clickLaunchChallenge(ALERTS_CARDS);
        mouseHoverSubmenu(page);
        rightClick(page);
        doubleClick(page);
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
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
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

    private static void mouseHoverSubmenu(Page page) {

        Locator hoverLocator = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Hover Over Me"));
        hoverLocator.hover();
        assert page.locator(".hover-dropdown-menu").isVisible();
        page.locator("#hover-option-2").click();
        assert page.locator("#mouse-output").isVisible();
        validateMessage(page,
                "Hover Action: Option 2 clicked successfully.");
    }

    private static void rightClick(Page page){

        Locator menu = page.locator("#context-box");
            menu.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
            assert page.locator(".context-menu").isVisible();
        page.locator("#context-export-report").click();
        assert page.locator("#mouse-output").isVisible();
        validateMessage(page,
                "Context Menu Action: Export Report selected successfully.");
    }

    private static void doubleClick(Page page){
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Double Click Me")).dblclick();
        assert page.locator("#mouse-output").isVisible();
        validateMessage(page,
                "Mouse Action: Double Click verified successfully.");
        System.out.println("All Validations completed Successfully");
    }

    private static void validateMessage(Page page, String expectedText) {
        Locator resultLocator = page.locator("#mouse-output");
        String actualText = resultLocator.textContent();
        assertEquals(expectedText, actualText,
                "Validation failed");
    }
}
