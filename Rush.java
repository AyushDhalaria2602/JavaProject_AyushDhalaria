package JavaProjectEval1;

import java.util.Scanner;

public class Rush {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        DatabaseManager.initializeDatabase();

        MenuManager menu = new MenuManager();
        OrderManager orderManager = new OrderManager();
        KitchenQueue kitchen = new KitchenQueue();

        menu.addFood(new FoodItem(1, "Burger", 80));
        menu.addFood(new FoodItem(2, "Pizza", 150));
        menu.addFood(new FoodItem(3, "Sandwich", 60));
        menu.addFood(new FoodItem(4, "Cold Coffee", 50));
        menu.addFood(new FoodItem(5, "French Fries", 70));

        int choice = 0;

        do {
            System.out.println("\n===== DIGITAL CANTEEN RUSH MONITOR =====");
            System.out.println("1. View Food Menu");
            System.out.println("2. Add New Food");
            System.out.println("3. Place Order");
            System.out.println("4. View All Orders");
            System.out.println("5. Process Next Order");
            System.out.println("6. Sales Report");
            System.out.println("7. View Database Orders");
            System.out.println("8. Database Sales Report");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    menu.displayMenu();
                    break;

                case 2:
                    addNewFood(menu);
                    break;

                case 3:
                    placeOrder(menu, orderManager, kitchen);
                    break;

                case 4:
                    orderManager.displayOrders();
                    break;

                case 5:
                    kitchen.processNextOrder();
                    break;

                case 6:
                    orderManager.salesReport();
                    break;

                case 7:
                    DatabaseManager.displayOrders();
                    break;

                case 8:
                    DatabaseManager.salesReport();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }

    static void addNewFood(MenuManager menu) {

        System.out.print("Enter Food ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Food Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        if (id <= 0 || name.trim().isEmpty() || price <= 0) {
            System.out.println("Invalid food details!");
            return;
        }

        menu.addFood(new FoodItem(id, name, price));
    }

    static void placeOrder(MenuManager menu,
            OrderManager orderManager, KitchenQueue kitchen) {

        menu.displayMenu();

        System.out.print("Enter Food ID: ");
        int foodId = sc.nextInt();

        FoodItem food = menu.getFood(foodId);

        if (food == null) {
            System.out.println("Food not found!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int orderId = orderManager.generateOrderId();

        Order order = new Order(orderId, food, quantity);

        orderManager.addOrder(order);
        kitchen.addOrder(order);

        DatabaseManager.insertOrder(order);

        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Food: " + food.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: Rs. " + order.getTotal());
    }
}



