package com.example.drinkmenu;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.drinkmenu.model.Drink;

public class DrinkDetailActivity extends AppCompatActivity {

    private ImageView detailDrinkImage;
    private TextView detailDrinkName;
    private TextView detailDrinkPrice;
    private TextView detailDrinkDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drink_detail);

        // Enable back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize views
        detailDrinkImage = findViewById(R.id.detailDrinkImage);
        detailDrinkName = findViewById(R.id.detailDrinkName);
        detailDrinkPrice = findViewById(R.id.detailDrinkPrice);
        detailDrinkDescription = findViewById(R.id.detailDrinkDescription);

        // Get drink object from intent
        Drink drink = getIntent().getParcelableExtra("drink");

        if (drink != null) {
            // Set drink details
            detailDrinkName.setText(drink.getName());
            detailDrinkPrice.setText("฿" + drink.getPrice());
            detailDrinkDescription.setText(drink.getDescription());
            detailDrinkImage.setImageResource(drink.getImageResourceId());
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
