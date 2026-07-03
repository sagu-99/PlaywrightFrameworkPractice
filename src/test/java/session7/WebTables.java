package session7;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.util.ArrayList;
import java.util.List;

public class WebTables {

    public static void main(String[] args) {

      //  public static void getRoles(){//assignment
            Playwright playwright = Playwright.create();
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            BrowserContext browserContext = browser.newContext();
            Page page = browserContext.newPage();
            page.navigate("https://vinothqaacademy.com/webtable/");
            Locator table = page.locator("#myTable");
            Locator rows = table.getByRole(AriaRole.ROW);
            //Locator cells = rows.getByRole(AriaRole.CELL);

           // Locator roles = page.locator("table tr d:nth-childt(3)");
           // Locator roles = page.locator("//table//tr//td[3]");
            System.out.println("Total Roles:" + rows.count());
        List<String> list = new ArrayList<String>();

            for (int i = 1; i< rows.count(); i++){
                    Locator cell =  rows.nth(i).getByRole(AriaRole.CELL).nth(2);
                //System.out.println(cell.innerText());
                list.add(cell.innerText());
            }
        System.out.println(list.toString());


        }
    }