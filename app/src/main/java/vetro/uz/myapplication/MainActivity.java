package vetro.uz.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import vetro.uz.myapplication.repository.InfoData;
import vetro.uz.myapplication.repository.InfoDataRow;
import vetro.uz.myapplication.repository.Repository;
import vetro.uz.myapplication.repository.RepositoryRow;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerRowMenu;
    private LinearLayout containerColumnMenu;

    private Repository repository;
    private RepositoryRow repositoryRow;
    private List<View> foodRowViews;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        initData();
        setupCategoryRow();
        setupFoodGrid();
    }

    private void initViews() {
        containerRowMenu = findViewById(R.id.container_row_menu);
        containerColumnMenu = findViewById(R.id.container_column_menu);

    }

    private void initData() {
        repository = new Repository();
        repositoryRow = new RepositoryRow();
        foodRowViews = new ArrayList<>();
    }

    private void setupCategoryRow() {
        List<InfoDataRow> categories = repositoryRow.getList();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (InfoDataRow category : categories) {
            View itemView = inflater.inflate(R.layout.item_row, containerRowMenu, false);

            ImageView imgCategory = itemView.findViewById(R.id.img_row_food_picture);
            TextView txtCategoryName = itemView.findViewById(R.id.txt_row_food_name);

            imgCategory.setImageResource(category.getFoodFeacture());
            txtCategoryName.setText(category.getFoodName());

            containerRowMenu.addView(itemView);
        }
    }

    private void setupFoodGrid() {
        List<InfoData> foods = repository.getList();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < foods.size(); i += 2) {
            View rowView = inflater.inflate(R.layout.item_full_menu, containerColumnMenu, false);

            setupLeftCard(rowView, foods.get(i));

            if (i + 1 < foods.size()) {
                setupRightCard(rowView, foods.get(i + 1));
            }

            containerColumnMenu.addView(rowView);
            foodRowViews.add(rowView);
        }
    }

    private void setupLeftCard(View rowView, InfoData food) {
        LinearLayout cardLeft = rowView.findViewById(R.id.card_left);
        ImageView imgFoodLeft = rowView.findViewById(R.id.img_food_left);
        TextView txtFoodNameLeft = rowView.findViewById(R.id.txt_food_name_left);
        TextView txtFoodTypeLeft = rowView.findViewById(R.id.txt_food_type_left);
        TextView txtFoodPriceLeft = rowView.findViewById(R.id.txt_food_price_left);

        imgFoodLeft.setImageResource(food.getFoodFeacture());
        txtFoodNameLeft.setText(food.getFoodName());
        txtFoodTypeLeft.setText(food.getFoodType());
        txtFoodPriceLeft.setText(String.format(Locale.US, "$%.2f", food.getFoodPrice()));

        cardLeft.setOnClickListener(v -> openDetailActivity(food));


    }

    private void setupRightCard(View rowView, InfoData food) {
        LinearLayout cardRight = rowView.findViewById(R.id.card_right);
        ImageView imgFoodRight = rowView.findViewById(R.id.img_food_right);
        TextView txtFoodNameRight = rowView.findViewById(R.id.txt_food_name_right);
        TextView txtFoodTypeRight = rowView.findViewById(R.id.txt_food_type_right);
        TextView txtFoodPriceRight = rowView.findViewById(R.id.txt_food_price_right);

        cardRight.setVisibility(View.VISIBLE);
        imgFoodRight.setImageResource(food.getFoodFeacture());
        txtFoodNameRight.setText(food.getFoodName());
        txtFoodTypeRight.setText(food.getFoodType());
        txtFoodPriceRight.setText(String.format(Locale.US, "$%.2f", food.getFoodPrice()));

        cardRight.setOnClickListener(v -> openDetailActivity(food));


    }




    private void openDetailActivity(InfoData food) {
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("food_name", food.getFoodName());
        intent.putExtra("food_type", food.getFoodType());
        intent.putExtra("food_price", food.getFoodPrice());
        intent.putExtra("food_image", food.getFoodFeacture());
        startActivity(intent);
    }


}