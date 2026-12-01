package JavaProjectEval1;


import java.util.ArrayList;

public class OrderManager {

    private ArrayList<Order> orders = new ArrayList<>();

    private int nextOrderId;

    public OrderManager() {
        nextOrderId = DatabaseManager.getNextOrderId();
    }

    public int generateOrderId() {
        return nextOrderId++;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void displayOrders() {

        if (orders.isEmpty()) {
            System.out.println("No orders available!");
            return;
        }

        System.out.println("\nID\tFood\tQuantity\tBill\tStatus");

        for (Order order : orders) {
            order.displayOrder();
        }
    }

    public void salesReport() {

        double totalSales = 0;

        for (Order order : orders) {

            if (order.getStatus().equals("Completed")) {
                totalSales += order.getTotal();
            }
        }

        System.out.println("\n----- SALES REPORT -----");
        System.out.println("Total Orders: " + orders.size());
        System.out.println("Completed Sales: Rs. " + totalSales);
    }
}



