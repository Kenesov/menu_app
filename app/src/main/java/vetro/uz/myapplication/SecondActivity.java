package vetro.uz.myapplication;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class SecondActivity extends AppCompatActivity {

    private ImageView imgFoodDetail;
    private TextView txtFoodNameDetail;
    private TextView txtFoodTypeDetail;
    private TextView txtPriceDetail;
    private TextView txtQuantityDetail;
    private FrameLayout btnBack;
    private FrameLayout btnMinusDetail;
    private FrameLayout btnPlusDetail;

    private int quantity = 1;
    private double foodPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        getIntentData();
        setupClickListeners();
    }

    private void initViews() {
        imgFoodDetail = findViewById(R.id.img_food_detail);
        txtFoodNameDetail = findViewById(R.id.txt_food_name_detail);
        txtFoodTypeDetail = findViewById(R.id.txt_food_type_detail);
        txtPriceDetail = findViewById(R.id.txt_price_detail);
        txtQuantityDetail = findViewById(R.id.txt_quantity_detail);
        btnBack = findViewById(R.id.btn_back);
        btnMinusDetail = findViewById(R.id.btn_minus_detail);
        btnPlusDetail = findViewById(R.id.btn_plus_detail);
    }

    private void getIntentData() {
        String foodName = getIntent().getStringExtra("food_name");
        String foodType = getIntent().getStringExtra("food_type");
        foodPrice = getIntent().getDoubleExtra("food_price", 0.0);
        int foodImage = getIntent().getIntExtra("food_image", R.drawable.food1);

        txtFoodNameDetail.setText(foodName);
        txtFoodTypeDetail.setText(foodType);
        txtPriceDetail.setText(String.format(Locale.US, "$%.2f", foodPrice));
        imgFoodDetail.setImageResource(foodImage);
    }

    private void setupClickListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnPlusDetail.setOnClickListener(v -> {
            quantity++;
            txtQuantityDetail.setText(String.valueOf(quantity));
        });

        btnMinusDetail.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                txtQuantityDetail.setText(String.valueOf(quantity));
            }
        });
    }
}