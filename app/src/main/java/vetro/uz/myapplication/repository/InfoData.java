package vetro.uz.myapplication.repository;

public class InfoData {
    private String foodName;
    private int foodFeacture;
    private String foodType;
    private Double foodPrice;

    public InfoData(String foodName, int foodFeacture, String foodType, Double foodPrice){
        this.foodName = foodName;
        this.foodFeacture = foodFeacture;
        this.foodType = foodType;
        this.foodPrice = foodPrice;
    }

    public Double getFoodPrice() {
        return foodPrice;
    }

    public int getFoodFeacture() {
        return foodFeacture;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getFoodType() {
        return foodType;
    }
}
