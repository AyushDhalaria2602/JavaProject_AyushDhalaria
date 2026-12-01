package JavaProjectEval1;

public class FoodItem {


    private int id;
    private String name;
    private double price;

    public FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void displayFood() {
        System.out.println(id + "\t" + name + "\tRs. " + price);
    }
}



