package vetro.uz.myapplication.repository;

import java.util.ArrayList;
import java.util.List;

import vetro.uz.myapplication.R;

public class Repository {
    private List<InfoData> list;

    public Repository(){
        list = new ArrayList<>();
        list.add(new InfoData("Briyani Rice", R.drawable.food1,"Main Course", 12.50));
        list.add(new InfoData("Italian Spagethi...", R.drawable.food2,"Main Course", 20.25));
        list.add(new InfoData("Almond Cake", R.drawable.food3,"Dessert", 15.12));
        list.add(new InfoData("Steak & Caviar", R.drawable.food4,"Main Course", 72.15));
        list.add(new InfoData("Briyani Rice", R.drawable.food1,"Main Course", 12.50));
        list.add(new InfoData("Italian Spagethi...", R.drawable.food2,"Main Course", 20.25));

    }

    public List<InfoData> getList() {
        return list;
    }
}
