package session12;

import com.microsoft.playwright.options.RequestOptions;
import session12.Pojo.OrderPet;

public class PrepareOrderRequest {

    public static RequestOptions requestOptions(){
        RequestOptions requestOption = RequestOptions.create()
                .setHeader("accept","application/json")
                .setHeader("Content-Type","application/json");
        return requestOption;
    }

    public static OrderPet prepareOrder(){
        OrderPet orderPet = new OrderPet();
        orderPet.setId(29);
        orderPet.setPetId(1234);
        orderPet.setQuantity(2);
        orderPet.setShipDate("2026-07-15T16:51:29.436Z");
        orderPet.setStatus("placed");
        orderPet.setComplete(true);
        return orderPet;
    }

}
