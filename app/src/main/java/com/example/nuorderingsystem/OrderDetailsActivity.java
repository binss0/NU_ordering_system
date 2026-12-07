
package com.example.nuorderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        TextView txtCustomer = findViewById(R.id.txtCustomer);
        TextView txtOrderDetails = findViewById(R.id.txtOrderDetails);
        TextView txtTotal = findViewById(R.id.txtTotal);

        Button btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        // Receive information from FoodMenuActivity
        String username = getIntent().getStringExtra("username");
        String order = getIntent().getStringExtra("order");
        double total = getIntent().getDoubleExtra("total", 0);

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        if (order == null) {
            order = "No items selected";
        }

        // Display order details
        txtCustomer.setText("Customer: " + username);
        txtOrderDetails.setText(order);
        txtTotal.setText(String.format("Price: ₱%.2f", total));

        // Share Order button
        String finalUsername = username;
        String finalOrder = order;

        btnPlaceOrder.setOnClickListener(v -> {

            String shareMessage =
                    "NU ORDERING SYSTEM\n\n" +
                            "ORDER SUMMARY\n\n" +
                            finalOrder +
                            "\nCustomer: " + finalUsername +
                            "\nPrice: ₱" + String.format("%.2f", total);

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);

            startActivity(Intent.createChooser(
                    shareIntent, "Share Your Order"
            ));
        });
    }
}
