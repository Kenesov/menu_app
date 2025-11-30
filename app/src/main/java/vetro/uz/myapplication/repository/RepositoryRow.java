package vetro.uz.myapplication.repository;

import java.util.ArrayList;
import java.util.List;

import vetro.uz.myapplication.R;

public class RepositoryRow {
    private List<InfoDataRow> list;

    public RepositoryRow(){
         list = new ArrayList<>();
         list.add(new InfoDataRow(R.drawable.all_food,"All"));
         list.add(new InfoDataRow(R.drawable.pasta, "Mie"));
         list.add(new InfoDataRow(R.drawable.fastfood,"Junkfood"));
         list.add(new InfoDataRow(R.drawable.drink, "Drink"));
         list.add(new InfoDataRow(R.drawable.seafood,"Seafood"));
    }

    public List<InfoDataRow> getList() {
        return list;
    }
}
