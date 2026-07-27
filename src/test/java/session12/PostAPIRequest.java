package session12;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;
import session12.Pojo.OrderPet;
import session12.Pojo.OrderResponse;


import java.io.IOException;

public class PostAPIRequest {
    private static APIRequestContext apiContext;
    static Gson gson;

    public static APIResponse createUser() throws IOException {

        Playwright playwright = Playwright.create();
        apiContext = playwright.request().newContext();
        gson = new Gson();
        String jsonBody = gson.toJson(PrepareOrderRequest.prepareOrder());
        APIResponse apiResponse = apiContext.post("https://petstore.swagger.io/v2/store/order",
                PrepareOrderRequest.requestOptions().setData(jsonBody));

        apiResponse.status();

        validateResponse(apiResponse);
        return apiResponse;
    }

    public static void validateResponse(APIResponse response) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode responseBody = objectMapper.readTree(response.body());
        String jsonPrettyResponse = responseBody.toPrettyString();
        System.out.println(jsonPrettyResponse);
        Assert.assertEquals(response.status(), 200);
        OrderResponse responseOrder = gson.fromJson(jsonPrettyResponse.toString(), OrderResponse.class);
        Assert.assertEquals(responseOrder.getStatus(), "placed");
        Assert.assertEquals(responseOrder.getQuantity(), 2);
    }

    public static void main(String[] args) throws IOException {
        createUser();
    }

}
