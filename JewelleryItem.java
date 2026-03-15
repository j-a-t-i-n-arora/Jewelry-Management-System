public class JewelleryItem{
    //columns of the table
    private int id;
    private String name;
    private String category;
    private double weightGrams;
    private double price;
    private int stockQuantity;
    private String origin;

    //constructor 1 for fetching data
    public JewelleryItem(int id , String name , String category , double weightGrams , double price , int stockQuantity , String origin){
        this.id = id;
        this.name = name;
        this.category = category;
        this.weightGrams = weightGrams;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.origin = origin;
    }

    //constructor 2 for adding new item
    public JewelleryItem(String name , String category , double weightGrams , double price , int stockQuantity , String origin){
        this.name = name;
        this.category = category;
        this.weightGrams = weightGrams;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.origin = origin;
    }

    // getters 
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getCategory(){
        return category;
    }
    public double getWeightGrams(){
        return weightGrams;
    }
    public double getPrice(){
        return price;
    }
    public int getStockQuantity(){
        return stockQuantity;
    }
    public String getOrigin(){
        return origin;
    }

    public String toString(){
        return String.format("ID: %d | %s (%s) | Source: %s | Weight: %.2fg | Price: ₹%.2f | Stock: %d", 
                id, name, category, origin, weightGrams, price, stockQuantity);
    }





}