package JavaProjectEval1;



import java.util.HashMap;

public class MenuManager {

    private HashMap<Integer, FoodItem> foodMenu = new HashMap<>();

    public void addFood(FoodItem food) {

        if (foodMenu.containsKey(food.getId())) {
            System.out.println("Food ID already exists!");
            return;
        }

        foodMenu.put(food.getId(), food);

        DatabaseManager.insertFood(food);

        System.out.println("Food added successfully!");
    }

    public FoodItem getFood(int id) {
        return foodMenu.get(id);
    }

    public void displayMenu() {

        System.out.println("\n----- FOOD MENU -----");
        System.out.println("ID\tName\tPrice");

        for (FoodItem food : foodMenu.values()) {
            food.displayFood();
        }
    }
}



