package JavaProjectEval1;

public class Order {


    private int orderId;
    private FoodItem food;
    private int quantity;
    private String status;

    public Order(int orderId, FoodItem food, int quantity) {

        this.orderId = orderId;
        this.food = food;
        this.quantity = quantity;
        this.status = "Pending";
    }

    public int getOrderId() {
        return orderId;
    }

    public FoodItem getFood() {
        return food;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return food.getPrice() * quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayOrder() {

        System.out.println(
            orderId + "\t" +
            food.getName() + "\t" +
            quantity + "\t" +
            getTotal() + "\t" +
            status
        );
    }
}


