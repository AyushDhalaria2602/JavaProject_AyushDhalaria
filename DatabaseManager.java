package JavaProjectEval1;

import java.sql.*;


public class DatabaseManager {

    private static final String URL =
        "jdbc:mysql://localhost:3306/canteen_db";

    private static final String USER = "root";

    // Apna MySQL password enter karna
    private static final String PASSWORD = "09876";
    // DATABASE CONNECTION
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // CREATE TABLES
    public static void initializeDatabase() {

        String foodTable =
            "CREATE TABLE IF NOT EXISTS food (" +
            "id INT PRIMARY KEY, " +
            "name VARCHAR(100), " +
            "price DOUBLE)";

        String orderTable =
            "CREATE TABLE IF NOT EXISTS orders (" +
            "order_id INT PRIMARY KEY, " +
            "food_id INT, " +
            "food_name VARCHAR(100), " +
            "quantity INT, " +
            "total DOUBLE, " +
            "status VARCHAR(30))";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate(foodTable);
            stmt.executeUpdate(orderTable);

            System.out.println("MySQL Database Connected!");
            System.out.println("Tables created successfully!");

        } catch (SQLException e) {

            System.out.println("Database Connection Error: "
                    + e.getMessage());
        }
    }

    // GET NEXT ORDER ID
    public static int getNextOrderId() {

        String sql =
            "SELECT COALESCE(MAX(order_id), 100) + 1 FROM orders";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {

            System.out.println("Order ID Error: " + e.getMessage());
        }

        return 101;
    }

    // INSERT FOOD
    public static void insertFood(FoodItem food) {

        String sql =
            "INSERT INTO food (id, name, price) VALUES (?, ?, ?) " +
            "ON DUPLICATE KEY UPDATE name=?, price=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, food.getId());
            ps.setString(2, food.getName());
            ps.setDouble(3, food.getPrice());
            ps.setString(4, food.getName());
            ps.setDouble(5, food.getPrice());

            ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Food Insert Error: " + e.getMessage());
        }
    }

    // INSERT ORDER
    public static void insertOrder(Order order) {

        String sql =
            "INSERT INTO orders " +
            "(order_id, food_id, food_name, quantity, total, status) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order.getOrderId());
            ps.setInt(2, order.getFood().getId());
            ps.setString(3, order.getFood().getName());
            ps.setInt(4, order.getQuantity());
            ps.setDouble(5, order.getTotal());
            ps.setString(6, order.getStatus());

            ps.executeUpdate();

            System.out.println("Order saved in MySQL!");

        } catch (SQLException e) {

            System.out.println("Order Insert Error: " + e.getMessage());
        }
    }

    // UPDATE ORDER STATUS
    public static void updateOrder(int orderId) {

        String sql =
            "UPDATE orders SET status=? WHERE order_id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Completed");
            ps.setInt(2, orderId);

            ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Update Error: " + e.getMessage());
        }
    }

    // DISPLAY DATABASE ORDERS
    public static void displayOrders() {

        String sql = "SELECT * FROM orders";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n----- DATABASE ORDERS -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    "Order ID: " + rs.getInt("order_id") +
                    " | Food: " + rs.getString("food_name") +
                    " | Quantity: " + rs.getInt("quantity") +
                    " | Total: Rs. " + rs.getDouble("total") +
                    " | Status: " + rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No database orders found.");
            }

        } catch (SQLException e) {

            System.out.println("Display Error: " + e.getMessage());
        }
    }

    // DATABASE SALES REPORT
    public static void salesReport() {

        String sql =
            "SELECT COUNT(*) AS total_orders, " +
            "COALESCE(SUM(total), 0) AS total_sales " +
            "FROM orders WHERE status='Completed'";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {

                System.out.println("\n----- DATABASE SALES REPORT -----");

                System.out.println(
                    "Completed Orders: " +
                    rs.getInt("total_orders")
                );

                System.out.println(
                    "Total Sales: Rs. " +
                    rs.getDouble("total_sales")
                );
            }

        } catch (SQLException e) {

            System.out.println("Sales Report Error: " + e.getMessage());
        }
    }
}


