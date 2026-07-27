package Challenges;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.json.JSONObject;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class FormsAndInputs {

    public static Page page;
    static String FORMS_CARDS = "Forms & Inputs";
    static String ALERTS_CARDS = "Alerts & Dialogs";
    static String TABLES_CARDS = "Tables & Pagination";
    static String ECOM_CARDS = "2. E-commerce Checkout";
    static String role = "QA Engineer";
    static String language = "Java";
    static String interest = "Test Automation";
    static String experienceLevel = "Mid-level (2-5 years)";
    static String startDate = "10-08-2026";
    static int skillLevel = 8;
    //private static final ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) {
        getPage().navigate("https://sdetlabs.netlify.app/");
        clickLaunchChallenge("Forms & Inputs");
        fillFormDetails(page);
        selectRole(page, role);
        selectInterests(page, interest);
        selectExperienceLevel(page, experienceLevel);
        selectStartDate(page, startDate);
        selectSkillRating(page, skillLevel);
        enterSecretCode(page);
        clickSubmitButton(page);
        validateFormSuccess(page);
        boolean success = validateJsonInPreTag(page);
        if(success)
            System.out.println("All the form values validated successfully");
        else
            System.out.checkError();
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

    public static void clickLaunchChallenge(String cardName) {
        Locator cards = getPage().locator(".card");
        Locator card = cards.filter(new Locator.FilterOptions().setHasText(cardName));
        Locator launchChallenge = card.getByRole(AriaRole.LINK);
        launchChallenge.click();
    }

    public static void fillFormDetails(Page page) {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Sagar");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("Sagar@123");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email Address")).fill("sagar@gmail.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Comments / Bio")).fill("Bio Info / Comments");

    }

    public static void selectRole(Page page, String role) {
        Locator combobox = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Primary Job Role"));
        combobox.selectOption(role);
    }

    public static void selectLanguage(Page page, String language) {
        Locator dropdown = page.getByRole(AriaRole.OPTION);
        dropdown.selectOption("Java");
    }

    public static void selectInterests(Page page, String interest) {
        page.getByLabel(interest).check();
    }

    public static void selectExperienceLevel(Page page, String expLevel) {
        page.getByLabel(expLevel).check();
    }

    private static void selectStartDate(Page page, String startDate) {
        Locator startDateLocator = page.locator("#start-date");
        startDateLocator.type("10-08-2026");
    }

    private static void selectSkillRating(Page page, int skillLevel) {
        Locator slider = page.getByRole(AriaRole.SLIDER);
        slider.click();
        int currentValue = Integer.parseInt(slider.getAttribute("value"));
        for (int i = currentValue; i < skillLevel; i++) {
                page.keyboard().press("ArrowRight");
        }
    }

    private static void enterSecretCode(Page page) {
        page.getByLabel("Enable Secret Input Field").check();
        page.getByPlaceholder("Type secret code here").fill("Playwright123");
    }

    private static void clickSubmitButton(Page page) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit Form")).click();
    }

    private static void validateFormSuccess(Page page) {
        assertThat(page.getByRole(AriaRole.STRONG)).containsText("Success");
    }

    public static boolean validateJsonInPreTag(Page page) {
        Locator preTag = page.locator("pre");

        // 1. Wait for the element to be visible
        assertThat(preTag).isVisible();

        // 2. Extract the text
        String jsonText = preTag.innerText().trim();

        JSONObject obj = new JSONObject(jsonText);
        assert obj.getString("username").equals("Sagar");
        assert obj.getString("password").equals("Sagar@123");
        assert obj.getString("email").equals("sagar@gmail.com");
        assert obj.getString("comments").equals("Bio Info / Comments");
        assert obj.getString("jobRole").equals("qa");
        assert obj.getJSONArray("languages").toList().contains("java");
        assert obj.getJSONArray("interests").toList().contains("automation");
        assert obj.getString("experienceLevel").equals("mid");
        assert obj.getString("startDate").equals("10-08-2026");
        assert obj.getString("skillRating").equals("8");
        assert obj.getString("secretCode").equals("Playwright123");
        return true;
    }
}

