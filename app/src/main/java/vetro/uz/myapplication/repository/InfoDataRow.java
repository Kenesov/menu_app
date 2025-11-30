package vetro.uz.myapplication.repository;

public class InfoDataRow {
    private int foodFeacture;
    private String foodName;

    public InfoDataRow(int foodFeacture, String foodName){
        this.foodFeacture = foodFeacture;
        this.foodName = foodName;
    }

    public int getFoodFeacture() {
        return foodFeacture;
    }

    public String getFoodName() {
        return foodName;
    }
}
