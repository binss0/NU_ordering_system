
package com.example.nuorderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FoodMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_menu2);

        TextView txtWelcome = findViewById(R.id.txtWelcome);

        Intent foodDetails = new Intent(FoodMenuActivity.this, OrderDetailsActivity.class);

        CheckBox cbBurger = findViewById(R.id.cbBurger);
        CheckBox cbFries = findViewById(R.id.cbFries);
        CheckBox cbIcedTea = findViewById(R.id.cbIcedTea);

        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText("Welcome, " + username + "!");

        final String customer = username;

        btnViewOrder.setOnClickListener(v -> {

            StringBuilder order = new StringBuilder();
            double total = 0;

            if (cbBurger.isChecked()) {
                order.append("Burger - ₱65\n");
                total += 65;
            }

            if (cbFries.isChecked()) {
                order.append("Fries - ₱45\n");
                total += 45;
            }

            if (cbIcedTea.isChecked()) {
                order.append("Iced Tea - ₱35\n");
                total += 35;
            }

            if (order.length() == 0) {
                Toast.makeText(this,
                        "Please select at least one food item!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Open Order Summary Screen

            foodDetails.putExtra("username", customer);
            foodDetails.putExtra("order", order.toString());
            foodDetails.putExtra("total", total);

            startActivity(foodDetails);
        });
    }
}
