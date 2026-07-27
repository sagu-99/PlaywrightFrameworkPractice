package session12.Pojo;

public class OrderResponse {

    int id;
    int petId;
    int quantity;
    String shipDate;
    String status;
    boolean complete;

    public int getId() {
        return id;
    }

    public int getPetId() {
        return petId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getShipDate() {
        return shipDate;
    }

    public String getStatus() {
        return status;
    }

    public boolean isComplete() {
        return complete;
    }
}
