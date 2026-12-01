package JavaProjectEval1;


import java.util.Queue;
import java.util.LinkedList;

public class KitchenQueue {

    private Queue<Order> orderQueue = new LinkedList<>();

    public void addOrder(Order order) {

        orderQueue.add(order);

        System.out.println("Order added to kitchen queue!");
    }

    public void processNextOrder() {

        if (orderQueue.isEmpty()) {
            System.out.println("No pending orders in kitchen!");
            return;
        }

        // FIFO - First In First Out
        Order order = orderQueue.poll();

        order.setStatus("Completed");

        DatabaseManager.updateOrder(order.getOrderId());

        System.out.println("\nOrder processed successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Status: Completed");
    }
}



