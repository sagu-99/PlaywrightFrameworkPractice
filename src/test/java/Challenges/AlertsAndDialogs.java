package Challenges;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class AlertsAndDialogs {

    public static Page page;

    static String ALERTS_CARDS = "Alerts & Dialogs";

    public static void main(String[] args) {
        getPage().navigate("https://sdetlabs.netlify.app/");
        clickLaunchChallenge(ALERTS_CARDS);
        triggerAlerts(page);
        triggerConfirmAlert(page);
        promptAlert(page);
        openCustomModal(page);
        showToastNotification(page);
        teardown(page);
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

    public static void triggerAlerts(Page page) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Trigger Alert")).click();
        page.onDialog(dialog -> {
            dialog.accept();
                });
        System.out.println("Trigger Alert dialog verified");
    }

    private static void triggerConfirmAlert(Page page) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Trigger Confirm")).click();
        page.onceDialog(dialog -> {
            switch (dialog.type()) {
                case "alert":
                    dialog.accept();
                    break;
                case "confirm":
                    dialog.dismiss();
                    break;
            }
        });
        assertThat(page.locator("#dialog-output")).hasText("You clicked: OK");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Trigger Confirm")).click();
        assertThat(page.locator("#dialog-output")).hasText("You clicked: Cancel");
        System.out.println("Confirm Alert verified");
    }


    public static void promptAlert(Page page){
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Trigger Prompt")).click();
        page.onDialog(dialog -> {
            dialog.accept("Playwright Expert");
        });
        assertThat(page.locator("#dialog-output")).hasText("You entered: Playwright Expert");

    }

    public static void openCustomModal(Page page) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Open Custom Modal")).click();
        page.onceDialog(dialog -> {
            dialog.accept();
        });
        page.locator("#modal-accept-btn").click();
        assertThat(page.locator("#modal-output")).hasText("Modal Action: Terms Accepted successfully!");
        System.out.println("custom dialog validated successfully");
    }

    public static void showToastNotification(Page page) {
        String dialogMsg = "Toast Notification Displayed!";
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Show Toast Notification")).click();
        page.onceDialog(dialog -> {
           dialog.message();
           assertThat(page.locator("#toast-wrapper")).isVisible();

        });
        assertThat(page.locator("#toast-wrapper")).containsText("Toast Notification");
        System.out.println("Toast message validated successfully");
    }
}

