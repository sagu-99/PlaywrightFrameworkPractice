package session6;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class LocatorsCheckboxRadio {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://practice-automation.com/form-fields/");
        Locator name = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name"));
        name.fill("XYZ");
        Locator password = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
        password.fill("xyz@ERWYT");
        Locator favDrink = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Water"));
        favDrink.check();
        Locator favDrink1 = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Wine"));
        favDrink1.check();
        Locator favColor = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Red").setExact(true));
        favColor.check();
        Locator blueRadioButton = page.getByLabel("Blue").nth(1);
        blueRadioButton.setChecked(true);
      //  page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions()).selectOption("Yes");

        // Locate the combobox/dropdown element
        Locator combobox = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions());

        // Option A: Select by visible text (label)
       // combobox.selectOption(new SelectOption().setLabel("Yes"));

        // Option B: Select by the HTML 'value' attribute
        combobox.selectOption(new SelectOption().setLabel("No"));

        // Option C: Select by index (0-based)
        combobox.selectOption(new SelectOption().setIndex(3));
    }
}


